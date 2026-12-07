package com.christonline.querydesk;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsIntent;

/**
 * Opens Query Desk in a Chrome Custom Tab. Google sign-in is blocked inside
 * plain WebViews, so a Custom Tab (which shares Chrome's sign-in) is used.
 */
public class MainActivity extends Activity {

    static final String URL =
        "https://script.google.com/a/macros/christuniversity.in/s/AKfycbzIxPd8WCRAv_9D9jtFYYqniSeFVvjd73f28E56QKTMG9ODnA0IruptGSUnvZKUCzNgsA/exec";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Uri uri = Uri.parse(URL);

        CustomTabColorSchemeParams light = new CustomTabColorSchemeParams.Builder()
            .setToolbarColor(0xFFFFFFFF)
            .setNavigationBarColor(0xFFFFFFFF)
            .build();
        CustomTabColorSchemeParams dark = new CustomTabColorSchemeParams.Builder()
            .setToolbarColor(0xFF1A1A19)
            .setNavigationBarColor(0xFF1A1A19)
            .build();

        CustomTabsIntent tab = new CustomTabsIntent.Builder()
            .setDefaultColorSchemeParams(light)
            .setColorSchemeParams(CustomTabsIntent.COLOR_SCHEME_DARK, dark)
            .setShowTitle(true)
            .setUrlBarHidingEnabled(true)
            .setShareState(CustomTabsIntent.SHARE_STATE_OFF)
            .build();

        try {
            tab.launchUrl(this, uri);
        } catch (ActivityNotFoundException e) {
            try {
                startActivity(new Intent(Intent.ACTION_VIEW, uri));
            } catch (ActivityNotFoundException e2) {
                Toast.makeText(this, "Please install Google Chrome to use Query Desk", Toast.LENGTH_LONG).show();
            }
        }
        finish();
    }
}
