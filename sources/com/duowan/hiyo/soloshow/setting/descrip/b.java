package com.duowan.hiyo.soloshow.setting.descrip;

import android.app.Dialog;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.e;
import com.yy.framework.core.ui.dialog.frame.f;
import com.yy.framework.core.ui.dialog.frame.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {
    private final int a;

    @Nullable
    private Dialog b;

    @Nullable
    private View c;

    @Nullable
    private YYTextView d;

    @Nullable
    private YYTextView f;

    @Nullable
    private RecycleImageView g;

    @Nullable
    private RecycleImageView h;

    @Nullable
    private YYTextView i;

    public b(int r1) {
        this.a = r1;
    }

    public static /* synthetic */ void a(b r0, View r1) {
        c(r0, r1);
    }

    private final void b() {
        RecycleImageView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setOnClickListener(new a(this));
        return;
    }

    private static final void c(b r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.b;
        if (r2 == null) goto L6;
        r2.dismiss();
        return;
    }

    private final void d() {
        View r0 = this.c;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        YYTextView r2 = (YYTextView) r0.findViewById(R.id.titleTv);
    L6:
        this.d = r2;
        View r3 = this.c;
        if (r3 == null) goto L9;
        YYTextView r4 = (YYTextView) r3.findViewById(R.id.subTitleTv);
    L10:
        this.f = r4;
        View r5 = this.c;
        if (r5 == null) goto L13;
        RecycleImageView r6 = (RecycleImageView) r5.findViewById(R.id.closeBt);
    L14:
        this.g = r6;
        View r7 = this.c;
        if (r7 == null) goto L17;
        RecycleImageView r8 = (RecycleImageView) r7.findViewById(R.id.ivContent);
    L18:
        this.h = r8;
        View r9 = this.c;
        if (r9 == null) goto L21;
        r1 = (YYTextView) r9.findViewById(R.id.profileCardContentTv);
    L21:
        this.i = r1;
        int r10 = this.a;
        if (r10 != 1) goto L24;
        YYTextView r11 = this.d;
        if (r11 == null) goto L63;
        r11.setText(x0.k(R.string.sync_solo_setting_introduce_profile_card_title));
    L63:
        YYTextView r12 = this.f;
        if (r12 == null) goto L67;
        r12.setText(x0.k(R.string.sync_solo_setting_introduce_profile_card_sub_title));
    L67:
        RecycleImageView r13 = this.h;
        if (r13 == null) goto L71;
        r13.setBackground(x0.e(R.drawable.bg_sync_solo_setting_introduce_profile_card));
    L71:
        YYTextView r14 = this.i;
        if (r14 == null) goto L80;
        r14.setVisibility(0);
        return;
    L80:
        return;
    L24:
        if (r10 != 2) goto L26;
        YYTextView r15 = this.d;
        if (r15 == null) goto L47;
        r15.setText(x0.k(R.string.sync_solo_setting_introduce_im_title));
    L47:
        YYTextView r16 = this.f;
        if (r16 == null) goto L51;
        r16.setText(x0.k(R.string.sync_solo_setting_introduce_im_sub_title));
    L51:
        RecycleImageView r17 = this.h;
        if (r17 == null) goto L55;
        r17.setBackground(x0.e(R.drawable.bg_sync_solo_setting_introduce_im));
    L55:
        YYTextView r18 = this.i;
        if (r18 == null) goto L79;
    L58:
        r18.setVisibility(8);
        return;
    L79:
        return;
    L26:
        if (r10 != 3) goto L77;
        YYTextView r19 = this.d;
        if (r19 == null) goto L32;
        r19.setText(x0.k(R.string.sync_solo_setting_introduce_game_title));
    L32:
        YYTextView r20 = this.f;
        if (r20 == null) goto L36;
        r20.setText(x0.k(R.string.sync_solo_setting_introduce_game_sub_title));
    L36:
        RecycleImageView r21 = this.h;
        if (r21 == null) goto L40;
        r21.setBackground(x0.e(R.drawable.bg_sync_solo_setting_introduce_game));
    L40:
        r18 = this.i;
        if (r18 != null) goto L58;
        return;
    L77:
        return;
    L17:
        r8 = null;
        goto L18
    L13:
        r6 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return g.M1;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@Nullable Dialog r4) {
        this.b = r4;
        if (r4 == null) goto L5;
        View r0 = LayoutInflater.from(r4.getContext()).inflate(R.layout.layout_sync_setting_des_dialog, null);
        this.c = r0;
        Intrinsics.e(r0);
        r4.setContentView(r0);
        r4.setCancelable(false);
        r4.setCanceledOnTouchOutside(false);
    L5:
        d();
        b();
    }
}
