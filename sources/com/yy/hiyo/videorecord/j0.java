package com.yy.hiyo.videorecord;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.videorecord.video.view.GameVideoView;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes9.dex */
public class j0 implements s {
    private boolean a;
    private int b;

    class a implements com.yy.hiyo.videorecord.video.a.e {
        final /* synthetic */ d.a a;
        final /* synthetic */ com.yy.weight.span.d b;
        final /* synthetic */ j0 c;

        a(j0 r1, d.a r2, com.yy.weight.span.d r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void O0(Bitmap r2, boolean r3) {
            this.a.O0(r2, r3);
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void Z() {
            this.a.Z();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public boolean a() {
            if (this.b != s.Y7) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void e() {
            this.a.e();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void g() {
            this.a.g();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public ViewGroup getBBSParent() {
            return this.a.getBBSParent();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void v() {
            this.a.v();
        }
    }

    class b implements com.yy.hiyo.videorecord.video.a.e {
        final /* synthetic */ d.a a;
        final /* synthetic */ j0 b;

        b(j0 r1, d.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void O0(Bitmap r2, boolean r3) {
            this.a.O0(r2, r3);
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void Z() {
            this.a.Z();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public /* synthetic */ boolean a() {
            return com.yy.hiyo.videorecord.video.b.a(this);
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void e() {
            this.a.e();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void g() {
            this.a.g();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public ViewGroup getBBSParent() {
            return this.a.getBBSParent();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void v() {
            this.a.v();
        }
    }

    class c implements com.yy.hiyo.videorecord.video.a.e {
        final /* synthetic */ d.a a;
        final /* synthetic */ j0 b;

        c(j0 r1, d.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void O0(Bitmap r2, boolean r3) {
            this.a.O0(r2, r3);
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void Z() {
            this.a.Z();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public boolean a() {
            return true;
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void e() {
            this.a.e();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public void g() {
            this.a.g();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public ViewGroup getBBSParent() {
            return this.a.getBBSParent();
        }

        @Override // com.yy.hiyo.videorecord.video.a.e
        public /* synthetic */ void v() {
            com.yy.hiyo.videorecord.video.b.b(this);
        }
    }

    public j0() {
        this.a = true;
    }

    private boolean b(int r5, int r6, LinearLayoutManager r7, s.a r8) {
        View r9 = r7.getChildAt(r6);
        if (r9 == null) goto L19;
        View r1 = r8.a(r9);
        if (r1 == null) goto L19;
        Object r2 = r1.getParent();
        if ((r2 instanceof View) == false) goto L19;
        if (VideoConstant.a((View) r2) <= VideoConstant.b) goto L19;
        if ((r1 instanceof com.yy.hiyo.videorecord.video.view.e) == true) goto L14;
    L16:
        r8.b(r9);
        int r10 = r5 + r6;
        com.yy.hiyo.videorecord.video.common.impl.c.x().R(r10);
        com.yy.base.logger.m.l("VideoPlayService", "auto play video location: " + r10, new Object[0]);
        return true;
    L14:
        if (((com.yy.hiyo.videorecord.video.view.e) r1).getIVideoPlayerManager() == null) goto L16;
        com.yy.hiyo.videorecord.video.common.impl.c.x().resume();
        return true;
    L19:
        return false;
    }

    private void c(RecyclerView r7, s.a r8) {
        if ((r7.getLayoutManager() instanceof LinearLayoutManager) == false) goto L33;
        LinearLayoutManager r9 = (LinearLayoutManager) r7.getLayoutManager();
        int r0 = this.b;
        boolean r1 = true;
        if (r0 == 0) goto L10;
        if (r0 <= 0) goto L8;
        boolean r2 = true;
    L9:
        this.a = r2;
        goto L10
    L8:
        r2 = false;
    L10:
        int r3 = r9.findFirstVisibleItemPosition();
        int r4 = r9.findLastVisibleItemPosition();
        int r5 = com.yy.hiyo.videorecord.video.common.impl.c.x().A();
        int r6 = r4 - r3;
        if (r3 > r5) goto L15;
        if (r5 > r4) goto L15;
        int r10 = r5 - r3;
    L18:
        if (r1 == false) goto L41;
        if (this.a == true) goto L21;
        if (r10 >= 0) goto L30;
        r1 = false;
    L30:
        if (b(r3, r10, r9, r8) == false) goto L32;
        r1 = false;
    L32:
        r10 = r10 - 1;
        goto L18
    L21:
        if (r10 <= r6) goto L24;
        r1 = false;
    L24:
        if (b(r3, r10, r9, r8) == false) goto L26;
        r1 = false;
    L26:
        r10 = r10 + 1;
        goto L18
    L41:
        return;
    L15:
        if (this.a == false) goto L17;
        r10 = 0;
        goto L18
    L17:
        r10 = r6;
        goto L18
    }

    @Override // com.yy.hiyo.videorecord.s
    public void BH(boolean r2) {
        com.yy.hiyo.videorecord.video.common.impl.c.x().L(r2);
    }

    @Override // com.yy.hiyo.videorecord.s
    public void Bj(b1 r1) {
        com.yy.hiyo.videorecord.video.common.impl.g.d(r1);
    }

    @Override // com.yy.hiyo.videorecord.s
    public i Gt(h r10, com.yy.hiyo.videorecord.base.a r11, boolean r12, Point r13, ViewGroup r14, Long r15) {
        if (r14 == null) goto L5;
        GameVideoView r8 = new GameVideoView(r14.getContext(), r10, r11, r12, r13, r15.longValue());
        r14.addView(r8);
        return r8;
    L5:
        return null;
    }

    @Override // com.yy.hiyo.videorecord.s
    public String I9() {
        return com.yy.hiyo.videorecord.utils.d.c(com.yy.base.g.b);
    }

    @Override // com.yy.hiyo.videorecord.s
    public String Jx() {
        return com.yy.hiyo.videorecord.video.common.impl.c.x().z();
    }

    @Override // com.yy.hiyo.videorecord.s
    public boolean Pe(@NonNull RecyclerView r1, int r2, int r3, s.a r4) {
        this.b += r3;
        if (com.yy.hiyo.videorecord.video.common.impl.c.x().isPlaying() == true) goto L5;
        return false;
    L5:
        if (VideoConstant.a(com.yy.hiyo.videorecord.video.common.impl.c.x().j()) >= VideoConstant.b) goto L13;
        com.yy.hiyo.video.base.player.e r5 = com.yy.hiyo.videorecord.video.common.impl.c.x().g();
        if ((r5 instanceof com.yy.hiyo.videorecord.video.view.e) == false) goto L9;
        ((com.yy.hiyo.videorecord.video.view.e) r5).setRealPause(true);
    L9:
        com.yy.hiyo.videorecord.video.common.impl.c.x().pause();
        return true;
    L13:
        return false;
    }

    @Override // com.yy.hiyo.videorecord.s
    public void V8(@NonNull RecyclerView r2, int r3, s.a r4) {
        if (com.yy.hiyo.videorecord.video.preload.f.e() == true) goto L5;
        return;
    L5:
        if (r3 != 0) goto L8;
        c(r2, r4);
        this.b = 0;
        return;
    }

    @Override // com.yy.hiyo.videorecord.s
    public String Yn() {
        StringBuilder r0 = new StringBuilder("normal");
        r0.append(",rgba4444");
        Context r1 = com.yy.base.g.b;
        if (r1 == null) goto L5;
        int r2 = com.ycloud.toolbox.gles.utils.c.d(r1);
    L6:
        if (r2 == 0) goto L8;
        r0.append(",etc1");
    L8:
        if (r2 == 0) goto L11;
        r0.append(",etc2");
    L11:
        return r0.toString();
    L5:
        r2 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.videorecord.s
    public d dO(d.a r4, com.yy.hiyo.videorecord.base.a r5) {
        return new com.yy.hiyo.videorecord.video.a(new c(this, r4), r5, false, null);
    }

    @Override // com.yy.hiyo.videorecord.s
    public void dm(LinkedList<w> r2) {
        com.yy.hiyo.videorecord.video.preload.e.a.h(r2);
    }

    @Override // com.yy.hiyo.videorecord.s
    public d fF(d.a r8, com.yy.hiyo.videorecord.base.a r9, boolean r10, com.yy.weight.span.d r11, ViewGroup r12) {
        return new com.yy.hiyo.videorecord.video.a(new b(this, r8), r9, r10, r11, r12);
    }

    @Override // com.yy.hiyo.videorecord.s
    public boolean isPlaying() {
        return com.yy.hiyo.videorecord.video.common.impl.c.x().isPlaying();
    }

    @Override // com.yy.hiyo.videorecord.s
    public d or(d.a r9, com.yy.hiyo.videorecord.base.a r10, boolean r11, com.yy.weight.span.d r12, ViewGroup r13, int r14) {
        return new com.yy.hiyo.videorecord.video.a(new a(this, r9, r12), r10, r11, r12, r13, r14);
    }

    @Override // com.yy.hiyo.videorecord.s
    public void pause() {
        com.yy.hiyo.videorecord.video.common.impl.c.x().pause();
    }

    @Override // com.yy.hiyo.videorecord.s
    public void resume() {
        com.yy.hiyo.videorecord.video.common.impl.c.x().resume();
    }

    @Override // com.yy.hiyo.videorecord.s
    public void stopPreload() {
        com.yy.hiyo.videorecord.video.preload.e.a.j();
    }

    @Override // com.yy.hiyo.videorecord.s
    public e xl() {
        return new com.yy.hiyo.videorecord.video.editvideoplayer.d();
    }
}
