package com.yy.im.module.room.widget;

import android.content.Context;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.wallet.base.ai.data.AiCimModuleInfo;
import com.yy.hiyo.wallet.base.ai.data.AiDetail;
import com.yy.hiyo.wallet.base.ai.data.ChatStat;
import com.yy.weight.span.ChainSpan;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.aipack.AIStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class AiFreeView extends YYTextView {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @Nullable
    private ChatStat b;

    @Nullable
    private AiDetail c;
    private long d;

    @JvmOverloads
    public AiFreeView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        setBackgroundResource(R.drawable.bg_ai_free_view);
        setPaddingRelative(CommonExtensionsKt.d(14).intValue(), 0, CommonExtensionsKt.d(5).intValue(), 0);
        setTextColor(com.yy.base.utils.i.e("#823900"));
        setTextSize(11.0f);
        setGravity(17);
    }

    private final void e(boolean r5) {
        int r0 = 0;
        if (r5 == true) goto L5;
    L10:
        if (r5 == true) goto L13;
        r0 = 8;
    L13:
        setVisibility(r0);
        return;
    L5:
        if (getVisibility() != 0) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L10;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "message_remaining_show").p("ai_character", String.valueOf(this.d)));
        goto L10
    L7:
        r1 = false;
        goto L8
    }

    @KvoMethodAnnotation(name = "kvo_ai_cim_remain", sourceClass = ChatStat.class)
    private final void onCountChange(com.yy.base.event.kvo.b r8) {
        boolean r0 = false;
        Object r9 = r8.n(0);
        Intrinsics.checkNotNullExpressionValue(r9, "kvoEvent.caseNewValue(0)");
        int r10 = ((Number) r9).intValue();
        TextAppearanceSpan r1 = com.yy.weight.span.f.d().e(11).c(com.yy.base.utils.i.e("#823900")).a(true).b();
        ChainSpan r3 = ChainSpan.b.c(ChainSpan.h, null, 1, null);
        String r4 = String.valueOf(r10);
        Intrinsics.checkNotNullExpressionValue(r1, "numSpan");
        r3.w(r4, new Object[]{r1}).h(new AnonymousClass1(this));
        AiDetail r2 = this.c;
        if (r2 == null) goto L5;
        int r5 = r2.getAiStatus();
    L6:
        if (r5 > 0) goto L8;
        return;
    L8:
        if (r5 != AIStatus.AI_STATUS_EFFECTING.getValue()) goto L10;
    L12:
        e(r0);
        return;
    L10:
        if (r10 > 3) goto L12;
        r0 = true;
        goto L12
    L5:
        r5 = 0;
        goto L6
    }

    @KvoMethodAnnotation(name = "kvo_ai_cim_ai_status", sourceClass = AiDetail.class)
    private final void onStatusChange(com.yy.base.event.kvo.b r8) {
        Object r9 = r8.n(0);
        Intrinsics.checkNotNullExpressionValue(r9, "kvoEvent.caseNewValue(0)");
        int r10 = ((Number) r9).intValue();
        if (r10 <= 0) goto L18;
        boolean r2 = true;
        if (r10 != AIStatus.AI_STATUS_EFFECTING.getValue()) goto L7;
        boolean r1 = true;
    L8:
        if (r1 == true) goto L16;
        ChatStat r3 = this.b;
        if (r3 == null) goto L12;
        long r4 = r3.getRemain();
    L14:
        if (r4 > 3) goto L16;
    L17:
        e(r2);
        goto L18
    L12:
        r4 = 0;
    L16:
        r2 = false;
        goto L17
    L7:
        r1 = false;
    L18:
        StringBuilder r5 = new StringBuilder();
        r5.append("onStatusChange status: ");
        r5.append(r10);
        r5.append(", times: ");
        ChatStat r11 = this.b;
        if (r11 == null) goto L21;
        Long r12 = Long.valueOf(r11.getRemain());
    L22:
        r5.append(r12);
        m.b("AiFreeView", r5.toString(), new Object[0]);
        return;
    L21:
        r12 = null;
        goto L22
    }

    public final void b(long r1) {
        this.d = r1;
        AiCimModuleInfo r2 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData();
        d(r2.getChatStat(), r2.getAiDetail());
    }

    public final void d(@NotNull ChatStat r2, @NotNull AiDetail r3) {
        Intrinsics.checkNotNullParameter(r2, "aiStatus");
        Intrinsics.checkNotNullParameter(r3, "aiDetail");
        this.b = r2;
        this.c = r3;
        this.a.d(r2);
        this.a.d(r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
