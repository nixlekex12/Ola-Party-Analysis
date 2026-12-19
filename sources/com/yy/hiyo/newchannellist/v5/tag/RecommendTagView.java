package com.yy.hiyo.newchannellist.v5.tag;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Space;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.f;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.b;
import com.yy.base.event.kvo.helper.a;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.g;
import com.yy.base.utils.i;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.NinePatchImageView;
import com.yy.hiyo.newchannellist.NewChannelListData;
import com.yy.hiyo.newchannellist.c0;
import com.yy.hiyo.newchannellist.h;
import com.yy.weight.extensions.k;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecommendTagView extends YYConstraintLayout {

    @NotNull
    private final NinePatchImageView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYSvgaImageView g;

    @NotNull
    private final YYSvgaImageView h;

    @NotNull
    private final Space i;

    @NotNull
    private final a j;
    private long k;

    public RecommendTagView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
        this.j = new a(this);
        View.inflate(r2, R.layout.layout_recom_tag_view, this);
        View r4 = findViewById(R.id.bgNinePatchImg);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.bgNinePatchImg)");
        this.d = (NinePatchImageView) r4;
        View r5 = findViewById(R.id.tvContent);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.tvContent)");
        YYTextView r6 = (YYTextView) r5;
        this.f = r6;
        View r7 = findViewById(R.id.rightSvga);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.rightSvga)");
        this.g = (YYSvgaImageView) r7;
        View r8 = findViewById(R.id.sweepSvga);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.sweepSvga)");
        this.h = (YYSvgaImageView) r8;
        View r9 = findViewById(R.id.space);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.space)");
        this.i = (Space) r9;
        setPadding(0, 0, f.a, 0);
        FontUtils.d(r6, FontUtils.b(FontUtils.FontType.ROBOTO_MEDIUM));
    }

    @KvoMethodAnnotation(name = "kvo_recommend_tag", sourceClass = NewChannelListData.class, thread = 1)
    private final void labelUpdate(b r8) {
        List r9 = (List) r8.o();
        c0 r0 = null;
        Object r1 = null;
        if (r9 == null) goto L14;
        Iterator r10 = r9.iterator();
    L6:
        if (r10.hasNext() == false) goto L13;
        Object r2 = r10.next();
        if (((c0) r2).e() != this.k) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L6;
        r1 = r2;
        goto L13
    L10:
        r3 = false;
    L13:
        r0 = (c0) r1;
    L14:
        r3(r0);
    }

    private final void r3(c0 r6) {
        if (r6 != null) goto L4;
    L30:
        k.E(this);
        return;
    L4:
        if (r6.g() != 1) goto L30;
        k.Y(this);
        this.i.setVisibility(8);
        Map<String, String> r0 = r6.c();
        if (r0 != null) goto L9;
    L12:
        boolean r1 = true;
    L13:
        if (r1 == true) goto L20;
        YYTextView r2 = this.f;
        String r3 = r6.c().get(SystemUtils.f());
        if (r3 != null) goto L18;
        r3 = "";
    L18:
        r2.setText(r3);
    L20:
        if (CommonExtensionsKt.k(r6.b()) == false) goto L23;
        this.f.setTextColor(i.f(r6.b(), -1));
    L23:
        if (CommonExtensionsKt.k(r6.d()) == false) goto L26;
        this.i.setVisibility(0);
        com.yy.framework.core.ui.svga.i.m(this.g, r6.d(), true);
    L26:
        if (CommonExtensionsKt.k(r6.a()) == false) goto L28;
        this.d.q(r6.a(), R.drawable.icon_pk_official_flag);
    L28:
        r6.f();
        return;
    L9:
        if (r0.isEmpty() == true) goto L12;
        r1 = false;
        goto L13
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(long r7) {
        if (g.e() == false) goto L9;
        if (d1.g("key_home_label_switch", true) == true) goto L9;
        k.E(this);
        return;
    L9:
        if (this.k != r7) goto L11;
        return;
    L11:
        this.k = r7;
        this.j.a();
        if (r7 <= 0) goto L24;
        NewChannelListData r0 = ((h) ServiceManagerProxy.getService(h.class)).M();
        this.j.d(r0);
        Iterator<T> r1 = r0.getRecomTagList().iterator();
    L15:
        if (r1.hasNext() == false) goto L22;
        Object r2 = r1.next();
        if (((c0) r2).e() != r7) goto L19;
        boolean r3 = true;
    L20:
        if (r3 == false) goto L15;
    L23:
        r3((c0) r2);
        return;
    L19:
        r3 = false;
        goto L20
    L22:
        r2 = null;
        goto L23
    L24:
        k.E(this);
    }
}
