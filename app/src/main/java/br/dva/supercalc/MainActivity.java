package br.dva.supercalc;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

/**
 * Supercalculadora DVA — científica, financeira, estatística e editor de equações.
 * DVABRAO SERVIÇOS LTDA — Daniel Vale Abrão (dvabrao@gmail.com)
 *
 * A tela fica entre a barra de status e a barra de navegação (3 botões), sem sobrepor nenhuma.
 * O app não usa internet: tudo vem de dentro do APK.
 */
public class MainActivity extends Activity {
    private static final String HOST = "https://supercalc.local/";
    private WebView web;
    private long lastBack = 0;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Window w = getWindow();
        if (Build.VERSION.SDK_INT >= 30) w.setDecorFitsSystemWindows(true); // não desenhar por baixo das barras
        w.setStatusBarColor(0xFF22252E);
        w.setNavigationBarColor(0xFF14161C);

        web = new WebView(this);
        web.setBackgroundColor(0xFF14161C);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true); // guarda pilha, memórias, tabela e equação
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setTextZoom(100);           // ignora o tamanho de fonte do sistema para não quebrar o layout
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest r) {
                String u = r.getUrl().toString();
                if (u.startsWith(HOST)) {
                    try { return new WebResourceResponse("text/html", "utf-8", getAssets().open("index.html")); }
                    catch (Exception e) { return null; }
                }
                return new WebResourceResponse("text/plain", "utf-8", 403, "Forbidden", null, null);
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) { return true; }
        });
        setContentView(web);
        if (b != null) web.restoreState(b); else web.loadUrl(HOST + "index.html");
    }

    @Override
    protected void onSaveInstanceState(Bundle out) { super.onSaveInstanceState(out); web.saveState(out); }

    @Override
    public void onBackPressed() {
        web.evaluateJavascript("(function(){var o=document.getElementById('ov');if(o&&o.classList.contains('on')){o.classList.remove('on');return true}return false})()", r -> {
            if ("true".equals(r)) return;
            long now = System.currentTimeMillis();
            if (now - lastBack < 2000) { finish(); return; }
            lastBack = now;
            Toast.makeText(this, "Toque em voltar de novo para sair", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    protected void onDestroy() { if (web != null) web.destroy(); super.onDestroy(); }
}
