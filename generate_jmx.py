#!/usr/bin/env python3
"""Generate a comprehensive JMeter test plan for Gym Management System."""

import xml.etree.ElementTree as ET
from xml.dom import minidom

def make_save_config():
    sc = ET.Element("value", attrib={"class": "SampleSaveConfiguration"})
    for tag in ["time","latency","timestamp","success","label","code","message",
                "threadName","dataType","encoding","assertions","subresults",
                "responseData","samplerData","xml","fieldNames","responseHeaders",
                "requestHeaders","responseDataOnError","saveAssertionResultsFailureMessage"]:
        el = ET.SubElement(sc, tag)
        el.text = "true" if tag not in ["encoding","responseData","samplerData","xml",
                                         "responseHeaders","requestHeaders","responseDataOnError"] else "false"
    for tag in ["assertionsResultsToSave"]:
        el = ET.SubElement(sc, tag)
        el.text = "0"
    for tag in ["bytes","sentBytes","url","threadCounts","idleTime","connectTime"]:
        el = ET.SubElement(sc, tag)
        el.text = "true"
    return sc

def make_result_collector(name, gui):
    rc = ET.Element("ResultCollector", guiclass=gui, testclass="ResultCollector", testname=name)
    bp = ET.SubElement(rc, "boolProp", name="ResultCollector.error_logging")
    bp.text = "false"
    op = ET.SubElement(rc, "objProp")
    n = ET.SubElement(op, "name")
    n.text = "saveConfig"
    op.append(make_save_config())
    sp = ET.SubElement(rc, "stringProp", name="filename")
    sp.text = ""
    return rc

def make_header_manager():
    hm = ET.Element("HeaderManager", guiclass="HeaderPanel", testclass="HeaderManager", testname="HTTP Header Manager")
    cp = ET.SubElement(hm, "collectionProp", name="HeaderManager.headers")
    ep = ET.SubElement(cp, "elementProp", name="", elementType="Header")
    ET.SubElement(ep, "stringProp", name="Header.name").text = "Content-Type"
    ET.SubElement(ep, "stringProp", name="Header.value").text = "application/json"
    return hm

def make_sampler(name, path, method="GET", body=None):
    s = ET.Element("HTTPSamplerProxy", guiclass="HttpTestSampleGui", testclass="HTTPSamplerProxy", testname=name)
    ET.SubElement(s, "stringProp", name="HTTPSampler.domain").text = "${baseUrl}"
    ET.SubElement(s, "stringProp", name="HTTPSampler.port").text = "${port}"
    ET.SubElement(s, "stringProp", name="HTTPSampler.protocol").text = "http"
    ET.SubElement(s, "stringProp", name="HTTPSampler.path").text = path
    ET.SubElement(s, "boolProp", name="HTTPSampler.follow_redirects").text = "true"
    ET.SubElement(s, "stringProp", name="HTTPSampler.method").text = method
    ET.SubElement(s, "boolProp", name="HTTPSampler.use_keepalive").text = "true"
    if body:
        ET.SubElement(s, "boolProp", name="HTTPSampler.postBodyRaw").text = "true"
        args = ET.SubElement(s, "elementProp", name="HTTPsampler.Arguments", elementType="Arguments")
        cp = ET.SubElement(args, "collectionProp", name="Arguments.arguments")
        ep = ET.SubElement(cp, "elementProp", name="", elementType="HTTPArgument")
        ET.SubElement(ep, "boolProp", name="HTTPArgument.always_encode").text = "false"
        ET.SubElement(ep, "stringProp", name="Argument.value").text = body
        ET.SubElement(ep, "stringProp", name="Argument.metadata").text = "="
    else:
        ET.SubElement(s, "boolProp", name="HTTPSampler.postBodyRaw").text = "false"
        args = ET.SubElement(s, "elementProp", name="HTTPsampler.Arguments", elementType="Arguments", guiclass="HTTPArgumentsPanel", testclass="Arguments")
        ET.SubElement(args, "collectionProp", name="Arguments.arguments")
    return s

def make_assertion(name, test_strings, test_type=2, resp_code=False):
    """Response Assertion. test_type: 2=contains, 1=matches, 8=equals."""
    ra = ET.Element("ResponseAssertion", guiclass="AssertionGui", testclass="ResponseAssertion", testname=name)
    cp = ET.SubElement(ra, "collectionProp", name="Asserion.test_strings")
    for ts in test_strings:
        sp = ET.SubElement(cp, "stringProp", name=str(abs(hash(ts))))
        sp.text = ts
    ET.SubElement(ra, "stringProp", name="Assertion.custom_message").text = ""
    if resp_code:
        ET.SubElement(ra, "stringProp", name="Assertion.test_field").text = "Assertion.response_code"
    else:
        ET.SubElement(ra, "stringProp", name="Assertion.test_field").text = "Assertion.response_data"
    ET.SubElement(ra, "intProp", name="Assertion.test_type").text = str(test_type)
    ET.SubElement(ra, "boolProp", name="Assertion.assume_success").text = "false"
    return ra

def make_duration_assertion(ms):
    da = ET.Element("DurationAssertion", guiclass="DurationAssertionGui", testclass="DurationAssertion", testname=f"Response Time < {ms}ms")
    ET.SubElement(da, "stringProp", name="DurationAssertion.duration").text = str(ms)
    return da

def make_thread_group(name, threads, ramp, loops="1", on_error="continue"):
    tg = ET.Element("ThreadGroup", guiclass="ThreadGroupGui", testclass="ThreadGroup", testname=name)
    ET.SubElement(tg, "intProp", name="ThreadGroup.num_threads").text = str(threads)
    ET.SubElement(tg, "intProp", name="ThreadGroup.ramp_time").text = str(ramp)
    ET.SubElement(tg, "boolProp", name="ThreadGroup.same_user_on_next_iteration").text = "true"
    ET.SubElement(tg, "stringProp", name="ThreadGroup.on_sample_error").text = on_error
    lc = ET.SubElement(tg, "elementProp", name="ThreadGroup.main_controller", elementType="LoopController", guiclass="LoopControlPanel", testclass="LoopController")
    ET.SubElement(lc, "stringProp", name="LoopController.loops").text = str(loops)
    ET.SubElement(lc, "boolProp", name="LoopController.continue_forever").text = "false"
    return tg

def make_constant_timer(delay_ms):
    ct = ET.Element("ConstantTimer", guiclass="ConstantTimerGui", testclass="ConstantTimer", testname="Think Time")
    ET.SubElement(ct, "stringProp", name="ConstantTimer.delay").text = str(delay_ms)
    return ct

def add_sampler_with_assertions(parent_ht, name, path, method="GET", body=None, 
                                 resp_code="200", duration_ms=2000):
    """Add a sampler + header + assertions into a hashTree."""
    parent_ht.append(make_sampler(name, path, method, body))
    sampler_ht = ET.SubElement(parent_ht, "hashTree")
    sampler_ht.append(make_header_manager())
    sampler_ht.append(ET.Element("hashTree"))
    sampler_ht.append(make_assertion(f"Verify HTTP {resp_code}", [resp_code], test_type=8, resp_code=True))
    sampler_ht.append(ET.Element("hashTree"))
    sampler_ht.append(make_duration_assertion(duration_ms))
    sampler_ht.append(ET.Element("hashTree"))

def build_jmx():
    root = ET.Element("jmeterTestPlan", version="1.2", properties="5.0", jmeter="5.6.3")
    root_ht = ET.SubElement(root, "hashTree")
    
    # Test Plan
    tp = ET.SubElement(root_ht, "TestPlan", guiclass="TestPlanGui", testclass="TestPlan", 
                       testname="Gym Management - Comprehensive Performance Test")
    args = ET.SubElement(tp, "elementProp", name="TestPlan.user_defined_variables", 
                         elementType="Arguments", guiclass="ArgumentsPanel", testclass="Arguments")
    cp = ET.SubElement(args, "collectionProp", name="Arguments.arguments")
    for vname, vval in [("baseUrl","localhost"),("port","8080")]:
        ep = ET.SubElement(cp, "elementProp", name=vname, elementType="Argument")
        ET.SubElement(ep, "stringProp", name="Argument.name").text = vname
        ET.SubElement(ep, "stringProp", name="Argument.value").text = vval
        ET.SubElement(ep, "stringProp", name="Argument.metadata").text = "="
    
    tp_ht = ET.SubElement(root_ht, "hashTree")
    
    # ===== GROUP 1: API Functional Load Test (100 users, multiple endpoints) =====
    tg1 = make_thread_group("TG1 - Multi-Endpoint Load Test", 100, 10, loops="2")
    tp_ht.append(tg1)
    tg1_ht = ET.SubElement(tp_ht, "hashTree")
    
    endpoints = [
        ("GET Dashboard Stats", "/api/v1/stats/dashboard", "GET", None, "200", 3000),
        ("GET Revenue Chart", "/api/v1/stats/revenue-chart", "GET", None, "200", 3000),
        ("GET Membership Distribution", "/api/v1/stats/membership-distribution", "GET", None, "200", 3000),
        ("GET Product Ranking", "/api/v1/stats/products/ranking", "GET", None, "200", 3000),
        ("GET Recent Activities", "/api/v1/stats/recent-activities", "GET", None, "200", 3000),
        ("GET All Members", "/api/members", "GET", None, "200", 5000),
        ("GET All Bills", "/api/bills", "GET", None, "200", 5000),
        ("GET All Products", "/api/products", "GET", None, "200", 3000),
        ("GET All Feedbacks", "/api/feedbacks", "GET", None, "200", 3000),
        ("GET Reception Today Stats", "/api/v1/stats/reception/today", "GET", None, "200", 3000),
    ]
    for name, path, method, body, code, dur in endpoints:
        add_sampler_with_assertions(tg1_ht, name, path, method, body, code, dur)
    
    tg1_ht.append(make_result_collector("View Results Tree", "ViewResultsFullVisualizer"))
    tg1_ht.append(ET.Element("hashTree"))
    tg1_ht.append(make_result_collector("Summary Report", "SummaryReport"))
    tg1_ht.append(ET.Element("hashTree"))
    
    # ===== GROUP 2: Stress Test (500 users, ramp 5s - aggressive) =====
    tg2 = make_thread_group("TG2 - Stress Test (500 Users / 5s Ramp)", 500, 5)
    tp_ht.append(tg2)
    tg2_ht = ET.SubElement(tp_ht, "hashTree")
    
    stress_eps = [
        ("STRESS - Dashboard", "/api/v1/stats/dashboard", "GET", None, "200", 5000),
        ("STRESS - Revenue Chart", "/api/v1/stats/revenue-chart", "GET", None, "200", 5000),
        ("STRESS - All Members", "/api/members", "GET", None, "200", 8000),
        ("STRESS - All Bills", "/api/bills", "GET", None, "200", 8000),
    ]
    for name, path, method, body, code, dur in stress_eps:
        add_sampler_with_assertions(tg2_ht, name, path, method, body, code, dur)
    
    tg2_ht.append(make_result_collector("Stress Test Results", "ViewResultsFullVisualizer"))
    tg2_ht.append(ET.Element("hashTree"))
    tg2_ht.append(make_result_collector("Stress Summary", "SummaryReport"))
    tg2_ht.append(ET.Element("hashTree"))
    
    # ===== GROUP 3: Negative & Error Handling Tests =====
    tg3 = make_thread_group("TG3 - Negative & Boundary Tests", 50, 5)
    tp_ht.append(tg3)
    tg3_ht = ET.SubElement(tp_ht, "hashTree")
    
    # Invalid member ID
    add_sampler_with_assertions(tg3_ht, "GET Member ID=99999 (Not Found)", "/api/members/99999", "GET", None, "500", 3000)
    # Invalid bill ID
    add_sampler_with_assertions(tg3_ht, "GET Bill ID=99999 (Not Found)", "/api/bills/99999", "GET", None, "500", 3000)
    # Invalid feedback ID
    add_sampler_with_assertions(tg3_ht, "GET Feedback ID=99999 (Not Found)", "/api/feedbacks/99999", "GET", None, "500", 3000)
    # Login with invalid credentials
    add_sampler_with_assertions(tg3_ht, "POST Login Invalid Credentials", "/api/auth/login", "POST",
        '{"email":"fake@notexist.com","password":"wrongpassword123"}', "400", 3000)
    # Login with empty body
    add_sampler_with_assertions(tg3_ht, "POST Login Empty Body", "/api/auth/login", "POST", '{}', "400", 3000)
    # Login with SQL injection attempt
    add_sampler_with_assertions(tg3_ht, "POST Login SQL Injection", "/api/auth/login", "POST",
        '{"email":"admin\' OR 1=1--","password":"password"}', "400", 3000)
    # GET non-existent endpoint
    add_sampler_with_assertions(tg3_ht, "GET Non-Existent Endpoint", "/api/nonexistent", "GET", None, "404", 3000)
    # XSS in query param
    add_sampler_with_assertions(tg3_ht, "GET Member Check Email XSS", "/api/members/check-email?email=<script>alert(1)</script>", "GET", None, "204", 3000)
    # Revenue chart with invalid year
    add_sampler_with_assertions(tg3_ht, "GET Revenue Chart year=-1", "/api/v1/stats/revenue-chart?year=-1", "GET", None, "200", 3000)
    add_sampler_with_assertions(tg3_ht, "GET Revenue Chart year=99999", "/api/v1/stats/revenue-chart?year=99999", "GET", None, "200", 3000)
    
    tg3_ht.append(make_result_collector("Negative Test Results", "ViewResultsFullVisualizer"))
    tg3_ht.append(ET.Element("hashTree"))
    tg3_ht.append(make_result_collector("Negative Summary", "SummaryReport"))
    tg3_ht.append(ET.Element("hashTree"))
    
    # ===== GROUP 4: Spike Test (1000 users, ramp 2s) =====
    tg4 = make_thread_group("TG4 - Spike Test (1000 Users / 2s)", 1000, 2)
    tp_ht.append(tg4)
    tg4_ht = ET.SubElement(tp_ht, "hashTree")
    
    add_sampler_with_assertions(tg4_ht, "SPIKE - Dashboard Stats", "/api/v1/stats/dashboard", "GET", None, "200", 10000)
    add_sampler_with_assertions(tg4_ht, "SPIKE - Revenue Chart", "/api/v1/stats/revenue-chart", "GET", None, "200", 10000)
    
    tg4_ht.append(make_result_collector("Spike Test Results", "ViewResultsFullVisualizer"))
    tg4_ht.append(ET.Element("hashTree"))
    tg4_ht.append(make_result_collector("Spike Summary", "SummaryReport"))
    tg4_ht.append(ET.Element("hashTree"))
    
    # ===== GROUP 5: Endurance Test (50 users, 5 loops) =====
    tg5 = make_thread_group("TG5 - Endurance Test (50 Users x 5 Loops)", 50, 10, loops="5")
    tp_ht.append(tg5)
    tg5_ht = ET.SubElement(tp_ht, "hashTree")
    
    tg5_ht.append(make_constant_timer(500))
    tg5_ht.append(ET.Element("hashTree"))
    
    endurance_eps = [
        ("ENDURANCE - Dashboard", "/api/v1/stats/dashboard", "GET", None, "200", 5000),
        ("ENDURANCE - Members List", "/api/members", "GET", None, "200", 5000),
        ("ENDURANCE - Products List", "/api/products", "GET", None, "200", 5000),
        ("ENDURANCE - Bills List", "/api/bills", "GET", None, "200", 5000),
        ("ENDURANCE - Revenue Chart", "/api/v1/stats/revenue-chart", "GET", None, "200", 5000),
    ]
    for name, path, method, body, code, dur in endurance_eps:
        add_sampler_with_assertions(tg5_ht, name, path, method, body, code, dur)
    
    tg5_ht.append(make_result_collector("Endurance Results", "ViewResultsFullVisualizer"))
    tg5_ht.append(ET.Element("hashTree"))
    tg5_ht.append(make_result_collector("Endurance Summary", "SummaryReport"))
    tg5_ht.append(ET.Element("hashTree"))
    
    # Pretty print
    xml_str = ET.tostring(root, encoding="unicode")
    dom = minidom.parseString(xml_str)
    return dom.toprettyxml(indent="  ", encoding=None)

if __name__ == "__main__":
    jmx = build_jmx()
    # Remove the xml declaration minidom adds since we want our own
    lines = jmx.split("\n")
    lines[0] = '<?xml version="1.0" encoding="UTF-8"?>'
    with open("gym_performance_test.jmx", "w", encoding="utf-8") as f:
        f.write("\n".join(lines))
    print("Generated gym_performance_test.jmx successfully!")
    print("Test Plan includes:")
    print("  TG1: Multi-Endpoint Load Test (100 users, 10 endpoints, 2 loops)")
    print("  TG2: Stress Test (500 users, 5s ramp, 4 endpoints)")
    print("  TG3: Negative & Boundary Tests (50 users, 10 scenarios)")
    print("  TG4: Spike Test (1000 users, 2s ramp)")
    print("  TG5: Endurance Test (50 users, 5 loops, 5 endpoints)")
    print("  Total: ~4250 requests expected")
