package com.siri.maintenance;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.JavascriptInterface;
import android.print.PrintManager;
import android.print.PrintAttributes;
public class MainActivity extends Activity {
 WebView web;
 @Override public void onCreate(Bundle b) { super.onCreate(b); web=new WebView(this); setContentView(web); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(false); web.getSettings().setAllowContentAccess(false); web.addJavascriptInterface(new Bridge(),"Android"); web.loadUrl("file:///android_asset/index.html"); }
 class Bridge { @JavascriptInterface public void printReport(){ runOnUiThread(()->{ PrintManager p=(PrintManager)getSystemService(PRINT_SERVICE); p.print("Siri Estates Maintenance",web.createPrintDocumentAdapter("Maintenance report"),new PrintAttributes.Builder().setMediaSize(PrintAttributes.MediaSize.ISO_A4).build()); }); } }
}
