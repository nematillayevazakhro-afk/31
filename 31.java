function tekshirMahsulot() {

  var sheet = SpreadsheetApp.getActiveSpreadsheet().getActiveSheet();

  var mahsulotNomi = sheet.getRange("B2").getValue();
  var minMiqdor = sheet.getRange("C2").getValue();
  var qoldiq = sheet.getRange("
