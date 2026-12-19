package com.yy.hiyo.videorecord.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.hiyo.videorecord.VideoConstant;
import com.yy.hiyo.videorecord.p;
import com.yy.hiyo.videorecord.s;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes9.dex */
public class h extends YYFrameLayout implements com.yy.hiyo.videorecord.d.a {
    private com.yy.hiyo.videorecord.d a;
    private com.yy.hiyo.videorecord.base.a b;
    private YYFrameLayout c;
    private YYLinearLayout d;
    private YYImageView f;

    class a implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.videorecord.video.c a;
        final /* synthetic */ h b;

        a(h r1, com.yy.hiyo.videorecord.video.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            com.yy.hiyo.videorecord.video.c r4 = this.a;
            if (r4 == null) goto L6;
            r4.D4();
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_page_challenge_click"));
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ com.yy.hiyo.videorecord.video.c a;
        final /* synthetic */ h b;

        b(h r1, com.yy.hiyo.videorecord.video.c r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            com.yy.hiyo.videorecord.video.c r4 = this.a;
            if (r4 == null) goto L6;
            r4.D4();
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_page_challenge_click"));
            return;
        }
    }

    public interface c {
        void exit();
    }

    public h(Context r8, com.yy.hiyo.videorecord.base.a r9, com.yy.hiyo.videorecord.video.c r10, final c r11) {
        super(r8);
        View r12 = View.inflate(r8, R.layout.layout_preview_video, this);
        this.c = (YYFrameLayout) r12.findViewById(R.id.mLayout);
        this.d = (YYLinearLayout) r12.findViewById(R.id.llChallenge);
        this.f = (YYImageView) r12.findViewById(R.id.imageBack);
        this.a = ((s) ServiceManagerProxy.c().U(s.class)).or(this, r9, false, s.Y7, null, VideoConstant.VideoType.DETAIL.getType());
        this.b = r9;
        this.d.setOnClickListener(new a(this, r10));
        YYLinearLayout r13 = this.d;
        if (TextUtils.isEmpty(r9.h) == false) goto L5;
        int r14 = 8;
    L6:
        r13.setVisibility(r14);
        this.f.setOnClickListener(new f(r11));
        return;
    L5:
        r14 = 0;
        goto L6
    }

    public h(Context r3, com.yy.hiyo.videorecord.base.a r4, com.yy.hiyo.videorecord.video.c r5, final c r6, p r7) {
        super(r3);
        ViewGroup r8 = r7.b(this);
        r8.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(r8);
        View r9 = View.inflate(r3, R.layout.layout_preview_video, r8);
        this.c = (YYFrameLayout) r9.findViewById(R.id.mLayout);
        this.d = (YYLinearLayout) r9.findViewById(R.id.llChallenge);
        this.f = (YYImageView) r9.findViewById(R.id.imageBack);
        this.a = ((s) ServiceManagerProxy.c().U(s.class)).dO(this, r4);
        this.b = r4;
        this.d.setOnClickListener(new b(this, r5));
        YYLinearLayout r10 = this.d;
        if (TextUtils.isEmpty(r4.h) == false) goto L5;
        int r11 = 8;
    L6:
        r10.setVisibility(r11);
        this.f.setOnClickListener(new g(r6));
        return;
    L5:
        r11 = 0;
        goto L6
    }

    public static /* synthetic */ void gc(c r0, View r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(c r0, View r1) {
        jc(r0, r1);
    }

    private static /* synthetic */ void jc(c r0, View r1) {
        r0.exit();
    }

    private static /* synthetic */ void lc(c r0, View r1) {
        r0.exit();
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void O0(Bitmap r1, boolean r2) {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void Z() {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void e() {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public void g() {
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public ViewGroup getBBSParent() {
        return this.c;
    }

    public View getNeedOffsetView() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void mc() {
        com.yy.hiyo.videorecord.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.l(this.b.g, false);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "video_page_page_show"));
        return;
    }

    public void setChangeState(boolean r2) {
        com.yy.hiyo.videorecord.d r3 = this.a;
        if (r3 == null) goto L6;
        r3.k(false);
        return;
    }

    @Override // com.yy.hiyo.videorecord.d.a
    public /* synthetic */ void v() {
        com.yy.hiyo.videorecord.c.c(this);
    }
}
