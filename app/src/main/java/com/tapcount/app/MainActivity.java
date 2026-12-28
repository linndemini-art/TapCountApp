package com.tapcount.app;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WebView web = new WebView(this);
        web.getSettings().setJavaScriptEnabled(true);
        web.getSettings().setDomStorageEnabled(true);
        web.setWebChromeClient(new WebChromeClient());
        web.setBackgroundColor(Color.rgb(20, 26, 44));

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(20, 26, 44));
        root.setFitsSystemWindows(true);
        root.addView(web);
        setContentView(root);

        web.loadUrl("file:///android_asset/index.html");
    }
}
