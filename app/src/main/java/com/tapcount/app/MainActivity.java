package com.tapcount.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.webkit.JsResult;
import android.app.AlertDialog;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebChromeClient(new WebChromeClient() {
    @Override
    public boolean onJsConfirm(WebView view, String url,
                               String message, JsResult result) {
        new AlertDialog.Builder(MainActivity.this)
            .setMessage(message)
            .setPositiveButton("OK", (d, w) -> result.confirm())
            .setNegativeButton("Cancel", (d, w) -> result.cancel())
            .setOnCancelListener(d -> result.cancel())
            .show();
        return true;
    }
});
        web.setBackgroundColor(Color.rgb(20, 26, 44));

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(20, 26, 44));
        root.setFitsSystemWindows(true);
        root.addView(web);
        setContentView(root);

        web.loadUrl("file:///android_asset/index.html");
    }
}
