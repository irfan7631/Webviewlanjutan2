package com.colb.webviewlanjutan2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.widget.Toast;

public class WebAppInterface {
    Context _context;
    Activity _activity;
    public WebAppInterface(MainActivity context, MainActivity activity) {
        _context = context;
        _activity = activity;
    }
    @JavascriptInterface
    public void showToast(String message)
    {
        Toast.makeText(_context, message, Toast.LENGTH_LONG).show();
    }

    @JavascriptInterface
    public void showSms()
    {
        Intent intent = new Intent(Intent.ACTION_MAIN);
        intent.addCategory(Intent.CATEGORY_APP_MESSAGING);
        _context.startActivity(intent);
    }

    @JavascriptInterface
    public void showWhatsApp(String mobilenumber, String message)
    {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(
                "https://wa.me/" + mobilenumber.replace("+", "") + "?text=" + Uri.encode(message)
        ));
        _context.startActivity(intent);
    }
}
