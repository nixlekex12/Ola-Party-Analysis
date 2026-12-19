package com.yy.hiyo.module.homepage.noticestart;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.k1;
import com.yy.base.utils.x0;
import com.yy.hiyo.home.base.homepage.data.NoticeMsgData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class NoticeStartShowView extends YYConstraintLayout {
    private NoticeStartAvatarView d;
    private NoticeStartAvatarView f;
    private NoticeStartAvatarView g;
    private YYTextView h;

    public NoticeStartShowView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public NoticeStartShowView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        View r5 = View.inflate(r2, R.layout.notice_start_show_layout, this);
        View r6 = r5.findViewById(R.id.avatarIv1);
        Intrinsics.checkNotNullExpressionValue(r6, "mView.findViewById(R.id.avatarIv1)");
        this.d = (NoticeStartAvatarView) r6;
        View r7 = r5.findViewById(R.id.avatarIv2);
        Intrinsics.checkNotNullExpressionValue(r7, "mView.findViewById(R.id.avatarIv2)");
        this.f = (NoticeStartAvatarView) r7;
        View r8 = r5.findViewById(R.id.avatarIv3);
        Intrinsics.checkNotNullExpressionValue(r8, "mView.findViewById(R.id.avatarIv3)");
        this.g = (NoticeStartAvatarView) r8;
        View r9 = r5.findViewById(R.id.tvNoticeMsg);
        Intrinsics.checkNotNullExpressionValue(r9, "mView.findViewById(R.id.tvNoticeMsg)");
        this.h = (YYTextView) r9;
    }

    private final CharSequence r3(long r5, String r7) {
        SpannableStringBuilder r6 = k1.a(new k1.b[]{s3(r7), new k1.c(x0.l(R.string.tip_more_than_one_waiting_you_show, new Object[]{Long.valueOf(r5)}), Color.parseColor("#ff333333"))});
        Intrinsics.checkNotNullExpressionValue(r6, "getSpannableString(getNi…3333\")\n                ))");
        return r6;
    }

    private final k1.c s3(String r3) {
        return new k1.c(r3 + ' ', Color.parseColor("#ffffc102"));
    }

    private final void setAvatars(List<String> r11) {
        int r5 = 8;
        NoticeStartAvatarView r6 = null;
        if ((!r11.isEmpty()) == false) goto L36;
        NoticeStartAvatarView r0 = this.d;
        if (r0 != null) goto L7;
        Intrinsics.x("mAvatarViewIv1");
        r0 = null;
    L7:
        r0.setAvatar(r11.get(0));
        if (r11.size() < 2) goto L14;
        NoticeStartAvatarView r1 = this.f;
        if (r1 != null) goto L12;
        Intrinsics.x("mAvatarViewIv2");
        r1 = null;
    L12:
        r1.setAvatar(r11.get(1));
    L14:
        if (r11.size() < 3) goto L19;
        NoticeStartAvatarView r2 = this.g;
        if (r2 != null) goto L18;
        Intrinsics.x("mAvatarViewIv3");
        r2 = null;
    L18:
        r2.setAvatar(r11.get(2));
    L19:
        NoticeStartAvatarView r3 = this.d;
        if (r3 != null) goto L22;
        Intrinsics.x("mAvatarViewIv1");
        r3 = null;
    L22:
        r3.setVisibility(0);
        NoticeStartAvatarView r4 = this.f;
        if (r4 != null) goto L26;
        Intrinsics.x("mAvatarViewIv2");
        r4 = null;
    L26:
        if (r11.size() < 2) goto L28;
        int r7 = 0;
    L29:
        r4.setVisibility(r7);
        NoticeStartAvatarView r8 = this.g;
        if (r8 != null) goto L32;
        Intrinsics.x("mAvatarViewIv3");
    L34:
        if (r11.size() < 3) goto L46;
        r5 = 0;
    L46:
        r6.setVisibility(r5);
        return;
    L32:
        r6 = r8;
        goto L34
    L28:
        r7 = 8;
        goto L29
    L36:
        NoticeStartAvatarView r12 = this.d;
        if (r12 != null) goto L39;
        Intrinsics.x("mAvatarViewIv1");
        r12 = null;
    L39:
        r12.setVisibility(8);
        NoticeStartAvatarView r13 = this.f;
        if (r13 != null) goto L42;
        Intrinsics.x("mAvatarViewIv2");
        r13 = null;
    L42:
        r13.setVisibility(8);
        NoticeStartAvatarView r14 = this.g;
        if (r14 != null) goto L45;
        Intrinsics.x("mAvatarViewIv3");
        goto L46
    L45:
        r6 = r14;
        goto L46
    }

    private final CharSequence t3(String r4) {
        SpannableStringBuilder r5 = k1.a(new k1.b[]{s3(r4), new k1.c(x0.k(R.string.tip_one_waiting_you_show), Color.parseColor("#ff333333"))});
        Intrinsics.checkNotNullExpressionValue(r5, "getSpannableString(getNi…3333\")\n                ))");
        return r5;
    }

    private final void u3(List<String> r4, long r5) {
        if ((!r4.isEmpty()) == false) goto L13;
        int r0 = r4.size();
        String r6 = r4.get(0);
        if (r0 != 1) goto L7;
        CharSequence r7 = t3(r6);
    L8:
        YYTextView r8 = this.h;
        if (r8 != null) goto L11;
        Intrinsics.x("tvNoticeMsg");
        r8 = null;
    L11:
        r8.setText(r7);
        return;
    L7:
        r7 = r3(r5, r6);
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@NotNull NoticeMsgData r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        setAvatars(r4.getAvatarList());
        u3(r4.getNickList(), r4.getNoticeNum());
    }
}
