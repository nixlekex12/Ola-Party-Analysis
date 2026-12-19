package com.yy.game.main.moudle.remotedebug;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.framework.core.ui.g0;
import com.yy.hago.gamesdk.remotedebug.RemoteGameDebugService;
import com.yy.hiyo.game.base.bean.BasicGameInfo;
import com.yy.hiyo.game.base.callback.IGameDownloadCallback;
import com.yy.weight.SwitchButton;

/* JADX INFO: loaded from: classes5.dex */
public class f extends YYFrameLayout implements IGameDownloadCallback {
    private com.yy.game.main.moudle.remotedebug.a a;
    private View b;
    private TextView c;
    private SimpleTitleBar d;
    private Button f;

    class a implements TextWatcher {
        final /* synthetic */ EditText a;
        final /* synthetic */ f b;

        a(f r1, EditText r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r2) {
            String r3 = this.a.getText().toString();
            if (Patterns.IP_ADDRESS.matcher(r3).matches() == false) goto L6;
            f.mc(this.b).FO(r3);
            d1.y("envgameremotelianyunip", r3);
            return;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public f(Context r1, g0 r2) {
        super(r1);
        this.a = (com.yy.game.main.moudle.remotedebug.a) r2;
        createView(r1);
    }

    private /* synthetic */ void Ac(View r3) {
        pc(String.format("%d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())}));
    }

    private /* synthetic */ void Bc(SwitchButton r1, SwitchButton r2, boolean r3, boolean r4) {
        d1.u("envgameremotescreen", r1.isChecked());
        this.a.EO(r3);
    }

    private /* synthetic */ void Cc(SwitchButton r1, View r2) {
        this.a.BO(r1.isChecked(), this);
    }

    private /* synthetic */ void Ec(View r1) {
        this.a.t();
    }

    private void createView(Context r2) {
        this.b = LayoutInflater.from(r2).inflate(R.layout.activity_remote_debug, this);
        initView();
    }

    public static /* synthetic */ void gc(f r0, View r1) {
        r0.Ac(r1);
    }

    public static /* synthetic */ void hc(f r0, View r1) {
        r0.Ec(r1);
    }

    private void initView() {
        xc();
        wc();
    }

    public static /* synthetic */ void jc(f r0, SwitchButton r1, SwitchButton r2, boolean r3, boolean r4) {
        r0.Bc(r1, r2, r3, r4);
    }

    public static /* synthetic */ void lc(f r0, SwitchButton r1, View r2) {
        r0.Cc(r1, r2);
    }

    static /* synthetic */ com.yy.game.main.moudle.remotedebug.a mc(f r0) {
        return r0.a;
    }

    private boolean pc(String r3) {
        Context r0 = this.b.getContext();     // Catch: Exception -> L5
        this.b.getContext();     // Catch: Exception -> L5
        ((ClipboardManager) r0.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", r3));     // Catch: Exception -> L5
        return true;
    L5:
        return false;
    }

    private void wc() {
        EditText r0 = (EditText) this.b.findViewById(R.id.game_download_url);
        TextView r1 = (TextView) this.b.findViewById(R.id.hago_uid);
        r0.addTextChangedListener(new a(this, r0));
        r0.setText(d1.p("envgameremotelianyunip", null));
        this.a.FO(r0.getText().toString());
        r1.setText(String.format("uid:%d", new Object[]{Long.valueOf(com.yy.appbase.account.b.n())}), null);
        this.c = (TextView) this.b.findViewById(R.id.remote_debug_tips);
        final SwitchButton r2 = (SwitchButton) this.b.findViewById(R.id.remote_screen_switch);
        r2.setChecked(d1.g("envgameremotescreen", false));
        this.b.findViewById(R.id.copy_uid_button).setOnClickListener(new c(this));
        this.a.EO(r2.isChecked());
        r2.setOnCheckedChangeListener(new d(this, r2));
        this.f = (Button) this.b.findViewById(R.id.start_remote_debug);
        uc();
        this.f.setOnClickListener(new e(this, r2));
    }

    private void xc() {
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.title_bar);
        this.d = r0;
        r0.setLeftTitle("RemoteDebug");
        this.d.C3(R.drawable.icon_nav_back, new b(this));
    }

    public void Fc(String r3) {
        RemoteGameDebugService.k.g(r3);
        ToastUtils.q(getContext(), r3, 0);
    }

    public void Ic() {
        this.f.setEnabled(true);
        this.f.setText("Start Usb Debug");
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
    public void onDownloadBegin(BasicGameInfo r2) {
        this.f.setEnabled(false);
        this.f.setText("Downloading Game");
    }

    @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
    public void onDownloadError(BasicGameInfo r2, int r3, String r4) {
        this.f.setEnabled(false);
        this.f.setText("Download Error");
        Fc("Download fail " + r3 + ", " + r4);
    }

    @Override // com.yy.hiyo.game.base.callback.IGameDownloadCallback
    public void onDownloadSucceed(BasicGameInfo r1) {
        Fc("Download Game Success");
    }

    public void qc() {
        this.f.setEnabled(true);
        this.f.setText("Start Wifi Debug");
    }

    public void uc() {
        this.f.setEnabled(false);
        this.f.setText("Ip not reachable by wifi or not usb debuggable");
    }
}
