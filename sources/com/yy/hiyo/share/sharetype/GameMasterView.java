package com.yy.hiyo.share.sharetype;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w1;
import com.yy.hiyo.dyres.api.DyResLoader;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public class GameMasterView extends YYConstraintLayout {
    private static String i = "GameMasterView";
    private Context d;
    private RecycleImageView f;
    private RecycleImageView g;
    private com.yy.hiyo.dyres.inner.d h;

    class a implements Runnable {
        final /* synthetic */ n a;
        final /* synthetic */ GameMasterView b;

        /* JADX INFO: renamed from: com.yy.hiyo.share.sharetype.GameMasterView$a$a, reason: collision with other inner class name */
        class RunnableC2345a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2345a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.a("");
            }
        }

        class b implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ a b;

            b(a r1, String r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.a.a(this.a);
            }
        }

        a(GameMasterView r1, n r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap r0 = com.yy.base.imageloader.q.b(this.b);
            if (r0 != null) goto L6;
            com.yy.base.taskexecutor.u.W(new RunnableC2345a(this));
            return;
        L6:
            com.yy.base.taskexecutor.u.W(new b(this, com.yy.base.imageloader.q.h(r0, "master_share", w1.d0(), Bitmap.CompressFormat.JPEG)));
        }
    }

    class b implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ GameMasterView a;

        b(GameMasterView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (com.yy.base.utils.r.e(r3) == true) goto L10;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            com.yy.base.logger.m.l(GameMasterView.r3(), "DyResLoader.updateMaster bitmap is null", new Object[0]);
            return;
        L8:
            BitmapDrawable r0 = new BitmapDrawable(r4);
            GameMasterView.s3(this.a).setImageDrawable(r0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r1) {
        }
    }

    static {
    }

    public GameMasterView(Context r2) {
        super(r2);
        this.h = com.yy.appbase.c.f;
        this.d = r2;
        t3();
    }

    public GameMasterView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = com.yy.appbase.c.f;
        this.d = r1;
        t3();
    }

    static /* synthetic */ String r3() {
        return i;
    }

    static /* synthetic */ RecycleImageView s3(GameMasterView r0) {
        return r0.g;
    }

    private void t3() {
        LayoutInflater.from(this.d).inflate(R.layout.layout_share_game_master, this, true);
        this.f = (RecycleImageView) findViewById(R.id.iv_share_bg);
        this.g = (RecycleImageView) findViewById(R.id.icon_master);
    }

    private void u3(n r2) {
        com.yy.base.taskexecutor.u.q(new a(this, r2));
        invalidate();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void v3(UserInfoKS r2, int r3, n r4) {
        if (r3 != 2) goto L7;
        com.yy.hiyo.dyres.inner.d r5 = com.yy.appbase.c.f;
    L5:
        this.h = r5;
    L9:
        DyResLoader.a.c(this.h, new b(this));
        u3(r4);
        return;
    L7:
        if (r3 != 1) goto L9;
        r5 = com.yy.appbase.c.g;
        goto L5
    }

    public void w3(int r2) {
        RecycleImageView r0 = this.f;
        if (r0 == null) goto L6;
        com.yy.base.imageloader.g.P(r0, r2);
        return;
    }
}
