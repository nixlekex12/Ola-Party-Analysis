package com.yy.hiyo.ktvtool.upload;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.yy.appbase.data.MusicPlaylistDBBean;
import com.yy.appbase.ui.toast.h;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.d;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.cbase.module.ktv.base.f;
import com.yy.weight.image.RoundConerImageView;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public class KTVUploadMusicWindow extends DefaultWindow implements View.OnClickListener, f {
    private ImageView a;
    private RelativeLayout b;
    private RelativeLayout c;
    private RoundConerImageView d;
    private TextView f;
    private TextView g;
    private EditText h;
    private View i;
    private TextView j;
    private EditText k;
    private View l;
    private TextView m;
    private TextView n;
    private RelativeLayout o;
    private TextView p;
    private LoadingStatusLayout q;
    private com.yy.hiyo.ktvtool.upload.a r;
    Runnable s;

    class a implements TextWatcher {
        final /* synthetic */ KTVUploadMusicWindow a;

        a(KTVUploadMusicWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
            if (r1.toString().length() <= 50) goto L5;
            KTVUploadMusicWindow.uc(this.a).setVisibility(0);
            View r5 = KTVUploadMusicWindow.wc(this.a);
            int r6 = R.color.red_ff4a;
        L6:
            r5.setBackgroundResource(r6);
            KTVUploadMusicWindow.xc(this.a);
            return;
        L5:
            KTVUploadMusicWindow.uc(this.a).setVisibility(4);
            r5 = KTVUploadMusicWindow.wc(this.a);
            r6 = R.color.color_eeeeee;
            goto L6
        }
    }

    class b implements TextWatcher {
        final /* synthetic */ KTVUploadMusicWindow a;

        b(KTVUploadMusicWindow r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable r1) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence r1, int r2, int r3, int r4) {
            if (r1.toString().length() <= 50) goto L5;
            KTVUploadMusicWindow.Ac(this.a).setVisibility(0);
            View r5 = KTVUploadMusicWindow.Bc(this.a);
            int r6 = R.color.red_ff4a;
        L6:
            r5.setBackgroundResource(r6);
            KTVUploadMusicWindow.xc(this.a);
            return;
        L5:
            KTVUploadMusicWindow.Ac(this.a).setVisibility(4);
            r5 = KTVUploadMusicWindow.Bc(this.a);
            r6 = R.color.color_eeeeee;
            goto L6
        }
    }

    class c implements Runnable {
        final /* synthetic */ KTVUploadMusicWindow a;

        c(KTVUploadMusicWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            KTVUploadMusicWindow.Cc(this.a).setVisibility(8);
            KTVUploadMusicWindow.Ec(this.a).setVisibility(0);
            com.yy.hiyo.ktvtool.report.a.b0();
        }
    }

    public KTVUploadMusicWindow(Context r2, com.yy.hiyo.ktvtool.upload.a r3) {
        super(r2, r3, "KTVUpload");
        this.s = new c(this);
        this.r = r3;
        Fc();
    }

    static /* synthetic */ TextView Ac(KTVUploadMusicWindow r0) {
        return r0.m;
    }

    static /* synthetic */ View Bc(KTVUploadMusicWindow r0) {
        return r0.l;
    }

    static /* synthetic */ LoadingStatusLayout Cc(KTVUploadMusicWindow r0) {
        return r0.q;
    }

    static /* synthetic */ RelativeLayout Ec(KTVUploadMusicWindow r0) {
        return r0.o;
    }

    private void Fc() {
        View r0 = LayoutInflater.from(getContext()).inflate(R.layout.window_upload_music_channel, getBarLayer(), true);
        this.a = (ImageView) r0.findViewById(R.id.iv_left_back);
        this.b = (RelativeLayout) r0.findViewById(R.id.layout_add_song);
        this.c = (RelativeLayout) r0.findViewById(R.id.layout_info_enter);
        this.d = (RoundConerImageView) r0.findViewById(R.id.iv_upload_info_photo);
        this.f = (TextView) r0.findViewById(R.id.tv_song_name);
        this.g = (TextView) r0.findViewById(R.id.tv_singer);
        this.h = (EditText) r0.findViewById(R.id.et_upload_name);
        this.i = r0.findViewById(R.id.view_name_base_line);
        this.j = (TextView) r0.findViewById(R.id.tv_name_error_tip);
        this.k = (EditText) r0.findViewById(R.id.et_upload_singer);
        this.l = r0.findViewById(R.id.view_singer_base_line);
        this.m = (TextView) r0.findViewById(R.id.tv_singer_error_tip);
        this.n = (TextView) r0.findViewById(R.id.tv_upload_btn);
        this.o = (RelativeLayout) r0.findViewById(R.id.layout_upload_success_tip);
        this.p = (TextView) r0.findViewById(R.id.tv_tip_ok);
        this.q = (LoadingStatusLayout) r0.findViewById(R.id.lsl_loading);
        this.a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.p.setOnClickListener(this);
        this.b.setVisibility(0);
        this.c.setVisibility(8);
        this.o.setVisibility(8);
        this.q.setVisibility(8);
        this.j.setVisibility(4);
        this.m.setVisibility(4);
        Kc();
        this.h.addTextChangedListener(new a(this));
        this.k.addTextChangedListener(new b(this));
    }

    private boolean Ic() {
        if (this.c.getVisibility() != 8) goto L6;
        return false;
    L6:
        if (TextUtils.isEmpty(this.h.getText().toString()) == false) goto L9;
        return false;
    L9:
        if (TextUtils.isEmpty(this.k.getText().toString()) == false) goto L12;
        return false;
    L12:
        if (this.j.getVisibility() != 0) goto L15;
        return false;
    L15:
        if (this.m.getVisibility() != 0) goto L17;
        return false;
    L17:
        return true;
    }

    private void Kc() {
        TextView r0 = this.n;
        if (Ic() == false) goto L5;
        int r1 = R.drawable.shape_red_radius_3dp;
    L6:
        r0.setBackgroundResource(r1);
        return;
    L5:
        r1 = R.drawable.shape_upload_btn_bg;
        goto L6
    }

    static /* synthetic */ TextView uc(KTVUploadMusicWindow r0) {
        return r0.j;
    }

    static /* synthetic */ View wc(KTVUploadMusicWindow r0) {
        return r0.i;
    }

    static /* synthetic */ void xc(KTVUploadMusicWindow r0) {
        r0.Kc();
    }

    public void Jc(MusicPlaylistDBBean r5) {
        if (r5 == null) goto L12;
        String r1 = "";
        g.S(this.d, "", R.drawable.icon_song_cover_default, R.drawable.icon_song_cover_default);
        String r0 = r5.getMusicName();
        TextView r2 = this.f;
        if (TextUtils.isEmpty(r0) == false) goto L6;
        r0 = "";
    L6:
        r2.setText(r0);
        String r6 = r5.getSinger();
        TextView r3 = this.g;
        if (TextUtils.isEmpty(r6) == true) goto L10;
        r1 = r6;
    L10:
        r3.setText(r1);
        this.b.setVisibility(8);
        this.c.setVisibility(0);
        Kc();
        return;
    }

    public void i1() {
        u.Y(this.s);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r4) {
        if (r4.getId() != R.id.iv_left_back) goto L6;
    L4:
        this.r.n();
        return;
    L6:
        if (r4.getId() != R.id.layout_add_song) goto L9;
    L7:
        v.r().a(d.OPEN_KTV_SCAN_LOCAL_MUSIC_WINDOW);
        return;
    L9:
        if (r4.getId() == R.id.layout_info_enter) goto L7;
        if (r4.getId() != R.id.tv_upload_btn) goto L26;
        com.yy.hiyo.ktvtool.report.a.Y();
        if (Ic() == true) goto L18;
        h.g(x0.k(R.string.tip_choose_local_song), 0);
        return;
    L18:
        if (com.yy.base.utils.network.g.N(getContext()) == true) goto L21;
        h.c(x0.k(R.string.network_error), 0);
        return;
    L21:
        this.q.setVisibility(0);
        int r5 = new Random().nextInt(5) * 1000;
        if (r5 > 0) goto L24;
        r5 = 3000;
    L24:
        u.X(this.s, r5);
        return;
    L26:
        if (r4.getId() == R.id.tv_tip_ok) goto L4;
    }
}
