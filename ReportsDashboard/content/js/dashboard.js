/*
   Licensed to the Apache Software Foundation (ASF) under one or more
   contributor license agreements.  See the NOTICE file distributed with
   this work for additional information regarding copyright ownership.
   The ASF licenses this file to You under the Apache License, Version 2.0
   (the "License"); you may not use this file except in compliance with
   the License.  You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

   Unless required by applicable law or agreed to in writing, software
   distributed under the License is distributed on an "AS IS" BASIS,
   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   See the License for the specific language governing permissions and
   limitations under the License.
*/
var showControllersOnly = false;
var seriesFilter = "";
var filtersOnlySampleSeries = true;

/*
 * Add header in statistics table to group metrics by category
 * format
 *
 */
function summaryTableHeader(header) {
    var newRow = header.insertRow(-1);
    newRow.className = "tablesorter-no-sort";
    var cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 1;
    cell.innerHTML = "Requests";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 3;
    cell.innerHTML = "Executions";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 7;
    cell.innerHTML = "Response Times (ms)";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 1;
    cell.innerHTML = "Throughput";
    newRow.appendChild(cell);

    cell = document.createElement('th');
    cell.setAttribute("data-sorter", false);
    cell.colSpan = 2;
    cell.innerHTML = "Network (KB/sec)";
    newRow.appendChild(cell);
}

/*
 * Populates the table identified by id parameter with the specified data and
 * format
 *
 */
function createTable(table, info, formatter, defaultSorts, seriesIndex, headerCreator) {
    var tableRef = table[0];

    // Create header and populate it with data.titles array
    var header = tableRef.createTHead();

    // Call callback is available
    if(headerCreator) {
        headerCreator(header);
    }

    var newRow = header.insertRow(-1);
    for (var index = 0; index < info.titles.length; index++) {
        var cell = document.createElement('th');
        cell.innerHTML = info.titles[index];
        newRow.appendChild(cell);
    }

    var tBody;

    // Create overall body if defined
    if(info.overall){
        tBody = document.createElement('tbody');
        tBody.className = "tablesorter-no-sort";
        tableRef.appendChild(tBody);
        var newRow = tBody.insertRow(-1);
        var data = info.overall.data;
        for(var index=0;index < data.length; index++){
            var cell = newRow.insertCell(-1);
            cell.innerHTML = formatter ? formatter(index, data[index]): data[index];
        }
    }

    // Create regular body
    tBody = document.createElement('tbody');
    tableRef.appendChild(tBody);

    var regexp;
    if(seriesFilter) {
        regexp = new RegExp(seriesFilter, 'i');
    }
    // Populate body with data.items array
    for(var index=0; index < info.items.length; index++){
        var item = info.items[index];
        if((!regexp || filtersOnlySampleSeries && !info.supportsControllersDiscrimination || regexp.test(item.data[seriesIndex]))
                &&
                (!showControllersOnly || !info.supportsControllersDiscrimination || item.isController)){
            if(item.data.length > 0) {
                var newRow = tBody.insertRow(-1);
                for(var col=0; col < item.data.length; col++){
                    var cell = newRow.insertCell(-1);
                    cell.innerHTML = formatter ? formatter(col, item.data[col]) : item.data[col];
                }
            }
        }
    }

    // Add support of columns sort
    table.tablesorter({sortList : defaultSorts});
}

$(document).ready(function() {

    // Customize table sorter default options
    $.extend( $.tablesorter.defaults, {
        theme: 'blue',
        cssInfoBlock: "tablesorter-no-sort",
        widthFixed: true,
        widgets: ['zebra']
    });

    var data = {"OkPercent": 94.78709677419354, "KoPercent": 5.212903225806452};
    var dataset = [
        {
            "label" : "FAIL",
            "data" : data.KoPercent,
            "color" : "#FF6347"
        },
        {
            "label" : "PASS",
            "data" : data.OkPercent,
            "color" : "#9ACD32"
        }];
    $.plot($("#flot-requests-summary"), dataset, {
        series : {
            pie : {
                show : true,
                radius : 1,
                label : {
                    show : true,
                    radius : 3 / 4,
                    formatter : function(label, series) {
                        return '<div style="font-size:8pt;text-align:center;padding:2px;color:white;">'
                            + label
                            + '<br/>'
                            + Math.round10(series.percent, -2)
                            + '%</div>';
                    },
                    background : {
                        opacity : 0.5,
                        color : '#000'
                    }
                }
            }
        },
        legend : {
            show : true
        }
    });

    // Creates APDEX table
    createTable($("#apdexTable"), {"supportsControllersDiscrimination": true, "overall": {"data": [0.44116129032258067, 500, 1500, "Total"], "isController": false}, "titles": ["Apdex", "T (Toleration threshold)", "F (Frustration threshold)", "Label"], "items": [{"data": [0.0, 500, 1500, "POST Login Empty Body"], "isController": false}, {"data": [0.0, 500, 1500, "GET Bill ID=99999 (Not Found)"], "isController": false}, {"data": [0.9175, 500, 1500, "GET All Products"], "isController": false}, {"data": [0.175, 500, 1500, "STRESS - Dashboard"], "isController": false}, {"data": [0.61, 500, 1500, "GET Revenue Chart"], "isController": false}, {"data": [0.982, 500, 1500, "ENDURANCE - Revenue Chart"], "isController": false}, {"data": [0.1985, 500, 1500, "SPIKE - Dashboard Stats"], "isController": false}, {"data": [0.056, 500, 1500, "SPIKE - Revenue Chart"], "isController": false}, {"data": [0.96, 500, 1500, "GET Revenue Chart year=99999"], "isController": false}, {"data": [0.307, 500, 1500, "STRESS - All Members"], "isController": false}, {"data": [0.0, 500, 1500, "POST Login SQL Injection"], "isController": false}, {"data": [0.8625, 500, 1500, "GET All Members"], "isController": false}, {"data": [0.187, 500, 1500, "STRESS - All Bills"], "isController": false}, {"data": [0.0, 500, 1500, "GET Member ID=99999 (Not Found)"], "isController": false}, {"data": [0.7125, 500, 1500, "GET Recent Activities"], "isController": false}, {"data": [0.5675, 500, 1500, "GET Dashboard Stats"], "isController": false}, {"data": [0.868, 500, 1500, "ENDURANCE - Members List"], "isController": false}, {"data": [0.896, 500, 1500, "ENDURANCE - Products List"], "isController": false}, {"data": [0.0, 500, 1500, "POST Login Invalid Credentials"], "isController": false}, {"data": [0.796, 500, 1500, "ENDURANCE - Dashboard"], "isController": false}, {"data": [0.0, 500, 1500, "GET Member Check Email XSS"], "isController": false}, {"data": [0.148, 500, 1500, "STRESS - Revenue Chart"], "isController": false}, {"data": [0.6575, 500, 1500, "GET Membership Distribution"], "isController": false}, {"data": [0.908, 500, 1500, "ENDURANCE - Bills List"], "isController": false}, {"data": [0.96, 500, 1500, "GET Reception Today Stats"], "isController": false}, {"data": [0.88, 500, 1500, "GET Revenue Chart year=-1"], "isController": false}, {"data": [0.695, 500, 1500, "GET Product Ranking"], "isController": false}, {"data": [0.945, 500, 1500, "GET All Feedbacks"], "isController": false}, {"data": [0.0, 500, 1500, "GET Feedback ID=99999 (Not Found)"], "isController": false}, {"data": [0.83, 500, 1500, "GET All Bills"], "isController": false}, {"data": [0.0, 500, 1500, "GET Non-Existent Endpoint"], "isController": false}]}, function(index, item){
        switch(index){
            case 0:
                item = item.toFixed(3);
                break;
            case 1:
            case 2:
                item = formatDuration(item);
                break;
        }
        return item;
    }, [[0, 0]], 3);

    // Create statistics table
    createTable($("#statisticsTable"), {"supportsControllersDiscrimination": true, "overall": {"data": ["Total", 7750, 404, 5.212903225806452, 1235.6010322580594, 0, 3728, 1275.0, 2595.0, 2696.0, 2923.959999999999, 280.87851551174253, 641.3487152073064, 45.003915876884605], "isController": false}, "titles": ["Label", "#Samples", "FAIL", "Error %", "Average", "Min", "Max", "Median", "90th pct", "95th pct", "99th pct", "Transactions/s", "Received", "Sent"], "items": [{"data": ["POST Login Empty Body", 50, 50, 100.0, 1596.3200000000002, 373, 2807, 1532.5, 2736.8, 2756.8, 2807.0, 7.531254707034192, 3.1698933386052115, 1.323853366470854], "isController": false}, {"data": ["GET Bill ID=99999 (Not Found)", 50, 50, 100.0, 1821.08, 1127, 2753, 1722.5, 2633.3, 2722.05, 2753.0, 6.076810889645114, 2.2550665410792416, 0.9435673158726301], "isController": false}, {"data": ["GET All Products", 200, 0, 0.0, 368.5699999999997, 4, 2630, 326.0, 540.9, 885.799999999999, 2459.5300000000016, 15.126304643775526, 87.93641752382393, 2.304397973075178], "isController": false}, {"data": ["STRESS - Dashboard", 500, 0, 0.0, 1876.8660000000002, 61, 3307, 2071.5, 2688.7000000000003, 2745.85, 2972.84, 67.15916722632639, 39.875755540631296, 10.887130624580255], "isController": false}, {"data": ["GET Revenue Chart", 200, 2, 1.0, 954.8000000000002, 2, 3331, 419.0, 2186.1, 2571.0, 3192.4200000000033, 12.130769697337296, 9.37054573300176, 2.013897313034512], "isController": false}, {"data": ["ENDURANCE - Revenue Chart", 250, 0, 0.0, 121.70799999999994, 1, 2406, 2.0, 371.20000000000005, 466.0499999999999, 1922.3000000000025, 14.398433450440592, 11.1222274016587, 2.3903649282958015], "isController": false}, {"data": ["SPIKE - Dashboard Stats", 1000, 0, 0.0, 1780.4490000000008, 120, 3408, 1727.5, 2703.0, 2756.95, 2999.0, 192.67822736030828, 114.40269749518303, 31.234947013487474], "isController": false}, {"data": ["SPIKE - Revenue Chart", 1000, 0, 0.0, 2109.883000000002, 2, 3186, 2133.5, 2666.0, 2711.95, 2957.9300000000003, 144.27932477276008, 111.45014247583322, 23.952622276727745], "isController": false}, {"data": ["GET Revenue Chart year=99999", 50, 0, 0.0, 419.02, 294, 805, 396.5, 478.0, 789.1499999999999, 805.0, 27.548209366391184, 21.11850034435262, 4.869361225895317], "isController": false}, {"data": ["STRESS - All Members", 500, 0, 0.0, 1481.0340000000008, 11, 3399, 1311.5, 2360.4000000000024, 2651.0, 2910.75, 48.79476920074168, 159.53602273836245, 7.385926978627891], "isController": false}, {"data": ["POST Login SQL Injection", 50, 50, 100.0, 802.9600000000002, 10, 2662, 382.5, 2200.7999999999997, 2575.5499999999993, 2662.0, 9.174311926605505, 3.8614535550458715, 2.042717889908257], "isController": false}, {"data": ["GET All Members", 200, 0, 0.0, 510.88000000000017, 7, 2763, 363.0, 942.1000000000001, 1882.3999999999978, 2668.670000000001, 11.690437222352116, 38.22224982464344, 1.7695486029927519], "isController": false}, {"data": ["STRESS - All Bills", 500, 0, 0.0, 1804.4279999999985, 163, 3533, 1733.5, 2723.9, 2817.7, 3004.9100000000008, 39.8851308232291, 350.9813611798022, 5.959399429642629], "isController": false}, {"data": ["GET Member ID=99999 (Not Found)", 50, 50, 100.0, 2026.7800000000002, 519, 2969, 2178.5, 2690.5, 2890.2, 2969.0, 7.505253677574302, 2.785152731912339, 1.1800252364154908], "isController": false}, {"data": ["GET Recent Activities", 200, 0, 0.0, 772.3850000000002, 76, 2904, 444.5, 1891.3000000000002, 2449.4999999999995, 2871.98, 11.40055862737274, 9.841888502536625, 1.9372042980106026], "isController": false}, {"data": ["GET Dashboard Stats", 200, 1, 0.5, 1117.7249999999988, 53, 3512, 536.0, 2469.4, 2749.6, 2992.6400000000003, 12.208521548040533, 7.2488096691490655, 1.979115797826883], "isController": false}, {"data": ["ENDURANCE - Members List", 250, 0, 0.0, 349.4439999999998, 2, 2793, 4.0, 1466.3000000000004, 2033.499999999999, 2744.29, 11.135361453832791, 36.407412253351744, 1.6855283450625806], "isController": false}, {"data": ["ENDURANCE - Products List", 250, 0, 0.0, 303.4599999999999, 2, 2794, 4.0, 1175.4000000000005, 1908.9999999999984, 2774.33, 12.514391550282825, 72.75212197151724, 1.9064893377383991], "isController": false}, {"data": ["POST Login Invalid Credentials", 50, 50, 100.0, 1873.84, 926, 3728, 1754.5, 2669.6, 2747.7999999999997, 3728.0, 6.040106305870983, 2.5422713064749938, 1.4038528328098574], "isController": false}, {"data": ["ENDURANCE - Dashboard", 250, 0, 0.0, 508.768, 7, 3384, 26.5, 1989.5000000000002, 2520.85, 2800.060000000001, 10.424050369011383, 6.189279906600508, 1.6898362902889545], "isController": false}, {"data": ["GET Member Check Email XSS", 50, 50, 100.0, 0.0, 0, 0, 0.0, 0.0, 0.0, 0.0, 16.778523489932887, 20.15389052013423, 0.0], "isController": false}, {"data": ["STRESS - Revenue Chart", 500, 0, 0.0, 1714.2299999999998, 2, 3118, 1660.0, 2569.9, 2659.0, 2854.59, 58.343057176196034, 45.06773264294049, 9.68585910151692], "isController": false}, {"data": ["GET Membership Distribution", 200, 0, 0.0, 909.0800000000002, 2, 2910, 385.0, 2366.3, 2627.3499999999995, 2820.330000000001, 11.804981702278361, 6.55960409042616, 2.0750944398536184], "isController": false}, {"data": ["ENDURANCE - Bills List", 250, 0, 0.0, 261.2680000000002, 6, 2843, 24.5, 554.5, 1696.0999999999995, 2838.94, 13.541328133463331, 119.16104278382623, 2.0232648480662982], "isController": false}, {"data": ["GET Reception Today Stats", 200, 0, 0.0, 282.32500000000005, 3, 1967, 293.5, 477.9, 543.9499999999998, 1510.920000000002, 19.936204146730464, 9.520316238038278, 3.3486592902711325], "isController": false}, {"data": ["GET Revenue Chart year=-1", 50, 0, 0.0, 528.0799999999999, 292, 2091, 363.0, 1217.4999999999995, 1613.2499999999968, 2091.0, 14.513788098693759, 11.12629263425254, 2.522904571843251], "isController": false}, {"data": ["GET Product Ranking", 200, 1, 0.5, 829.3199999999993, 16, 3196, 365.0, 2272.7000000000003, 2630.4999999999995, 2804.75, 11.484352569623887, 12.179694229112835, 1.9402275337352857], "isController": false}, {"data": ["GET All Feedbacks", 200, 0, 0.0, 332.85999999999984, 8, 2409, 328.0, 500.4000000000001, 658.1499999999999, 2285.4400000000087, 17.593244194229413, 7.4393307969739615, 2.697401697748065], "isController": false}, {"data": ["GET Feedback ID=99999 (Not Found)", 50, 50, 100.0, 1632.66, 536, 3658, 1420.5, 2537.8, 2797.8499999999985, 3658.0, 5.124000819840131, 1.9014846792375488, 0.815636849251896], "isController": false}, {"data": ["GET All Bills", 200, 0, 0.0, 512.5949999999998, 68, 2729, 425.5, 720.9000000000001, 1711.2999999999993, 2687.75, 12.57387149503332, 110.64761332201684, 1.878713221425877], "isController": false}, {"data": ["GET Non-Existent Endpoint", 50, 50, 100.0, 159.79999999999995, 2, 1362, 3.0, 860.9999999999999, 1339.6, 1362.0, 11.676786548341896, 4.333182508173751, 1.8130947863148061], "isController": false}]}, function(index, item){
        switch(index){
            // Errors pct
            case 3:
                item = item.toFixed(2) + '%';
                break;
            // Mean
            case 4:
            // Mean
            case 7:
            // Median
            case 8:
            // Percentile 1
            case 9:
            // Percentile 2
            case 10:
            // Percentile 3
            case 11:
            // Throughput
            case 12:
            // Kbytes/s
            case 13:
            // Sent Kbytes/s
                item = item.toFixed(2);
                break;
        }
        return item;
    }, [[0, 0]], 0, summaryTableHeader);

    // Create error table
    createTable($("#errorsTable"), {"supportsControllersDiscrimination": false, "titles": ["Type of error", "Number of errors", "% in errors", "% in all samples"], "items": [{"data": ["400", 150, 37.12871287128713, 1.935483870967742], "isController": false}, {"data": ["Test failed: code expected to equal /\\n\\n****** received  : [[[2]]]00\\n\\n****** comparison: [[[5]]]00\\n\\n/", 50, 12.376237623762377, 0.6451612903225806], "isController": false}, {"data": ["Non HTTP response code: java.net.URISyntaxException/Non HTTP response message: Illegal character in query at index 52: http://localhost:8080/api/members/check-email?email=&lt;script&gt;alert(1)&lt;/script&gt;", 50, 12.376237623762377, 0.6451612903225806], "isController": false}, {"data": ["403", 150, 37.12871287128713, 1.935483870967742], "isController": false}, {"data": ["The operation lasted too long: It took 3,196 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 2, 0.49504950495049505, 0.025806451612903226], "isController": false}, {"data": ["The operation lasted too long: It took 3,512 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 1, 0.24752475247524752, 0.012903225806451613], "isController": false}, {"data": ["The operation lasted too long: It took 3,331 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 1, 0.24752475247524752, 0.012903225806451613], "isController": false}]}, function(index, item){
        switch(index){
            case 2:
            case 3:
                item = item.toFixed(2) + '%';
                break;
        }
        return item;
    }, [[1, 1]]);

        // Create top5 errors by sampler
    createTable($("#top5ErrorsBySamplerTable"), {"supportsControllersDiscrimination": false, "overall": {"data": ["Total", 7750, 404, "400", 150, "403", 150, "Test failed: code expected to equal /\\n\\n****** received  : [[[2]]]00\\n\\n****** comparison: [[[5]]]00\\n\\n/", 50, "Non HTTP response code: java.net.URISyntaxException/Non HTTP response message: Illegal character in query at index 52: http://localhost:8080/api/members/check-email?email=&lt;script&gt;alert(1)&lt;/script&gt;", 50, "The operation lasted too long: It took 3,196 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 2], "isController": false}, "titles": ["Sample", "#Samples", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors", "Error", "#Errors"], "items": [{"data": ["POST Login Empty Body", 50, 50, "400", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": ["GET Bill ID=99999 (Not Found)", 50, 50, "403", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Revenue Chart", 200, 2, "The operation lasted too long: It took 3,196 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 1, "The operation lasted too long: It took 3,331 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 1, "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["POST Login SQL Injection", 50, 50, "400", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Member ID=99999 (Not Found)", 50, 50, "403", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Dashboard Stats", 200, 1, "The operation lasted too long: It took 3,512 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 1, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["POST Login Invalid Credentials", 50, 50, "400", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Member Check Email XSS", 50, 50, "Non HTTP response code: java.net.URISyntaxException/Non HTTP response message: Illegal character in query at index 52: http://localhost:8080/api/members/check-email?email=&lt;script&gt;alert(1)&lt;/script&gt;", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Product Ranking", 200, 1, "The operation lasted too long: It took 3,196 milliseconds, but should not have lasted longer than 3,000 milliseconds.", 1, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Feedback ID=99999 (Not Found)", 50, 50, "Test failed: code expected to equal /\\n\\n****** received  : [[[2]]]00\\n\\n****** comparison: [[[5]]]00\\n\\n/", 50, "", "", "", "", "", "", "", ""], "isController": false}, {"data": [], "isController": false}, {"data": ["GET Non-Existent Endpoint", 50, 50, "403", 50, "", "", "", "", "", "", "", ""], "isController": false}]}, function(index, item){
        return item;
    }, [[0, 0]], 0);

});
