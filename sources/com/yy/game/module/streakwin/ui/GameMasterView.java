package com.yy.game.module.streakwin.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.c;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.dyres.api.b;
import com.yy.hiyo.dyres.inner.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class GameMasterView extends YYConstraintLayout {
    private static String i = "GameMasterView";
    private Context d;
    private YYTextView f;
    private RecycleImageView g;
    private d h;

    class a implements b {
        final /* synthetic */ GameMasterView a;

        a(GameMasterView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L10;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            m.l(GameMasterView.r3(), "DyResLoader.icon_super_master bitmap is null", new Object[0]);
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

    public GameMasterView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = c.f;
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
        LayoutInflater.from(this.d).inflate(R.layout.game_master_layout, this);
        this.f = (YYTextView) findViewById(R.id.tv_earn_tittle);
        this.g = (RecycleImageView) findViewById(R.id.icon_img);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void u3(int r4) {
        String r0 = x0.k(R.string.short_tip_excellent);
        if (r4 != 2) goto L7;
        d r5 = c.f;
    L5:
        this.h = r5;
    L9:
        DyResLoader.a.c(this.h, new a(this));
        this.f.setText(r0);
        return;
    L7:
        if (r4 != 1) goto L9;
        r5 = c.g;
        goto L5
    }
}
