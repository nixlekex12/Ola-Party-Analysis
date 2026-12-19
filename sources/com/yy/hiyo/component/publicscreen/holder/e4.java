package com.yy.hiyo.component.publicscreen.holder;

import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.KtvBbsMsg;
import com.yy.hiyo.component.publicscreen.theme.themeview.YYThemeTextView;
import com.yy.weight.image.CircleImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e4 extends d<KtvBbsMsg> {

    @Nullable
    private CircleImageView r;

    @Nullable
    private YYThemeTextView s;

    @Nullable
    private YYTextView t;

    public static final class a extends ClickableSpan {
        final /* synthetic */ long a;
        final /* synthetic */ e4 b;

        a(long r1, e4 r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            Message r4 = Message.obtain();
            r4.what = com.yy.hiyo.channel.base.bean.a.k;
            r4.obj = Long.valueOf(this.a);
            com.yy.hiyo.component.publicscreen.callback.e r0 = this.b.d;
            if (r0 == null) goto L6;
            r0.b(r4);
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NotNull TextPaint r2) {
            Intrinsics.checkNotNullParameter(r2, "ds");
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    public e4(@NotNull View r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "view");
        super(r1, false);
        this.r = (CircleImageView) this.itemView.findViewById(R.id.iv_c_head);
        this.s = (YYThemeTextView) this.itemView.findViewById(R.id.tv_c_text);
        this.t = (YYTextView) this.itemView.findViewById(R.id.tv_btn_text);
    }

    public static /* synthetic */ void e0(long r0, e4 r2, View r3) {
        h0(r0, r2, r3);
    }

    public static /* synthetic */ void f0(String r0, View r1) {
        i0(r0, r1);
    }

    private static final void h0(long r1, e4 r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Message r5 = Message.obtain();
        r5.what = com.yy.hiyo.channel.base.bean.a.k;
        r5.obj = Long.valueOf(r1);
        com.yy.hiyo.component.publicscreen.callback.e r2 = r3.d;
        if (r2 == null) goto L6;
        r2.b(r5);
        return;
    }

    private static final void i0(String r2, View r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "succ_share_help_click"));
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.C0726a.a;
        Bundle r0 = new Bundle();
        r0.putSerializable("bbs_post_detail_postid", r2);
        r0.putBoolean("needBackToSquare", false);
        r0.putInt("bbs_post_detail_from", 11);
        r4.setData(r0);
        com.yy.framework.core.v.r().v(r4);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void P(BaseImMsg r1) {
        g0((KtvBbsMsg) r1);
    }

    public void g0(@Nullable KtvBbsMsg r18) {
        super.P(r18);
        if (r18 == null) goto L32;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", "succ_share_screen_show"));
        if (r18.getSongName() != null) goto L7;
        String r0 = "";
    L30:
        com.yy.base.imageloader.g.R(this.r, r18.getAvatarUrl(), R.drawable.icon_default_photo);     // Catch: Exception -> L27
        String r9 = com.yy.base.utils.x0.l(R.string.short_tips_ktv_share_publicscreen, new Object[]{r18.getNick(), r18.getSongName()});     // Catch: Exception -> L27
        ForegroundColorSpan r2 = new ForegroundColorSpan(com.yy.base.utils.i.e("#804a4a4a"));     // Catch: Exception -> L27
        final long r10 = r18.getFrom();     // Catch: Exception -> L27
        a r3 = new a(r10, this);     // Catch: Exception -> L27
        final String r12 = r18.getPostId();     // Catch: Exception -> L27
        SpannableString r13 = new SpannableString(r9);     // Catch: Exception -> L27
        r13.setSpan(r3, 0, r18.getNick().length(), 18);     // Catch: Exception -> L27
        r13.setSpan(r2, 0, r18.getNick().length(), 18);     // Catch: Exception -> L27
        ForegroundColorSpan r15 = new ForegroundColorSpan(com.yy.base.utils.i.e("#ff4a6d"));     // Catch: Exception -> L27
        Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L27
        if (kotlin.text.h.h0(r9, r0, 0, false, 6, null) < 0) goto L12;
        r13.setSpan(r15, kotlin.text.h.h0(r9, r0, 0, false, 6, null), kotlin.text.h.h0(r9, r0, 0, false, 6, null) + r0.length(), 18);     // Catch: Exception -> L27
    L12:
        YYThemeTextView r1 = this.s;     // Catch: Exception -> L27
        if (r1 == null) goto L16;
        r1.setMovementMethod(com.yy.appbase.ui.utils.c.a());     // Catch: Exception -> L27
    L16:
        YYThemeTextView r4 = this.s;     // Catch: Exception -> L27
        if (r4 == null) goto L20;
        r4.setText(r13);     // Catch: Exception -> L27
    L20:
        CircleImageView r5 = this.r;     // Catch: Exception -> L27
        if (r5 == null) goto L23;
        r5.setOnClickListener(new c4(r10, this));     // Catch: Exception -> L27
    L23:
        YYTextView r6 = this.t;     // Catch: Exception -> L27
        if (r6 == null) goto L33;
        r6.setOnClickListener(new d4(r12));     // Catch: Exception -> L27
        return;
    L33:
        return;
    L27:
        e = move-exception;
        com.yy.base.logger.m.l("ktvBbsHolder", e.toString(), new Object[0]);
        return;
    L7:
        r0 = '\"' + r18.getSongName() + '\"';
        goto L30
    }
}
