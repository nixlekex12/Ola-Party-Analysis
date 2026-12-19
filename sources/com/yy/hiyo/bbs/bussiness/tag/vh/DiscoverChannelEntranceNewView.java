package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverChannelEntranceNewView extends YYConstraintLayout {

    @Nullable
    private RoundImageView d;

    @Nullable
    private RoundImageView f;

    @Nullable
    private RoundImageView g;

    @Nullable
    private View h;

    @Nullable
    private View i;

    @Nullable
    private View j;

    public DiscoverChannelEntranceNewView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        View.inflate(getContext(), R.layout.item_discover_people_channel_new_entrance, this);
        this.d = (RoundImageView) findViewById(R.id.img0);
        this.f = (RoundImageView) findViewById(R.id.img1);
        this.g = (RoundImageView) findViewById(R.id.img2);
        this.h = findViewById(R.id.image0_stroke);
        this.i = findViewById(R.id.image1_stroke);
        this.j = findViewById(R.id.image2_stroke);
        setOnClickListener(new i1(this));
    }

    public DiscoverChannelEntranceNewView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        View.inflate(getContext(), R.layout.item_discover_people_channel_new_entrance, this);
        this.d = (RoundImageView) findViewById(R.id.img0);
        this.f = (RoundImageView) findViewById(R.id.img1);
        this.g = (RoundImageView) findViewById(R.id.img2);
        this.h = findViewById(R.id.image0_stroke);
        this.i = findViewById(R.id.image1_stroke);
        this.j = findViewById(R.id.image2_stroke);
        setOnClickListener(new i1(this));
    }

    public static /* synthetic */ void r3(DiscoverChannelEntranceNewView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(DiscoverChannelEntranceNewView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.v3();
    }

    public static final /* synthetic */ void t3(DiscoverChannelEntranceNewView r0, List r1) {
        r0.w3(r1);
    }

    private final void w3(List<String> r9) {
        if (r9 != null) goto L4;
    L76:
        com.yy.weight.extensions.k.E(this);
        return;
    L4:
        if (r9.isEmpty() == true) goto L76;
        com.yy.weight.extensions.k.Y(this);
        View r0 = this.h;
        if (r0 == null) goto L9;
        com.yy.weight.extensions.k.E(r0);
    L9:
        View r1 = this.i;
        if (r1 == null) goto L12;
        com.yy.weight.extensions.k.E(r1);
    L12:
        View r2 = this.j;
        if (r2 == null) goto L16;
        com.yy.weight.extensions.k.E(r2);
    L16:
        if (r9.size() <= 0) goto L57;
        com.yy.base.imageloader.g.Q(this.d, CommonExtensionsKt.C(r9.get(0), 27, 27, false, 4, null));
        View r3 = this.h;
        if (r3 == null) goto L20;
        com.yy.weight.extensions.k.Y(r3);
    L20:
        RoundImageView r4 = this.d;
        if (r4 == null) goto L24;
        com.yy.weight.extensions.k.Y(r4);
    L24:
        if (r9.size() <= 1) goto L45;
        com.yy.base.imageloader.g.Q(this.f, CommonExtensionsKt.C(r9.get(1), 27, 27, false, 4, null));
        View r5 = this.i;
        if (r5 == null) goto L28;
        com.yy.weight.extensions.k.Y(r5);
    L28:
        RoundImageView r6 = this.f;
        if (r6 == null) goto L32;
        com.yy.weight.extensions.k.Y(r6);
    L32:
        if (r9.size() <= 2) goto L39;
        com.yy.base.imageloader.g.Q(this.g, CommonExtensionsKt.C(r9.get(2), 27, 27, false, 4, null));
        View r10 = this.j;
        if (r10 == null) goto L36;
        com.yy.weight.extensions.k.Y(r10);
    L36:
        RoundImageView r11 = this.g;
        if (r11 == null) goto L78;
        com.yy.weight.extensions.k.Y(r11);
        return;
    L78:
        return;
    L39:
        View r12 = this.j;
        if (r12 == null) goto L42;
        com.yy.weight.extensions.k.E(r12);
    L42:
        RoundImageView r13 = this.g;
        if (r13 == null) goto L80;
    L74:
        com.yy.weight.extensions.k.E(r13);
        return;
    L80:
        return;
    L45:
        View r14 = this.i;
        if (r14 == null) goto L48;
        com.yy.weight.extensions.k.E(r14);
    L48:
        View r15 = this.j;
        if (r15 == null) goto L51;
        com.yy.weight.extensions.k.E(r15);
    L51:
        RoundImageView r16 = this.f;
        if (r16 == null) goto L54;
        com.yy.weight.extensions.k.E(r16);
    L54:
        r13 = this.g;
        if (r13 != null) goto L74;
        return;
    L57:
        View r17 = this.h;
        if (r17 == null) goto L60;
        com.yy.weight.extensions.k.E(r17);
    L60:
        View r18 = this.i;
        if (r18 == null) goto L63;
        com.yy.weight.extensions.k.E(r18);
    L63:
        View r19 = this.j;
        if (r19 == null) goto L66;
        com.yy.weight.extensions.k.E(r19);
    L66:
        RoundImageView r20 = this.d;
        if (r20 == null) goto L69;
        com.yy.weight.extensions.k.E(r20);
    L69:
        RoundImageView r21 = this.f;
        if (r21 == null) goto L72;
        com.yy.weight.extensions.k.E(r21);
    L72:
        r13 = this.g;
        if (r13 != null) goto L74;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void u3() {
        com.yy.hiyo.bbs.base.service.f r0 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r0 == null) goto L6;
        com.yy.hiyo.bbs.base.service.f.a.b(r0, new DiscoverChannelEntranceNewView$init$1(this), null, 2, null);
        return;
    }

    public final void v3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.g;
        DiscoveryChannelParams.From r2 = DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE;
        r0.obj = new DiscoveryChannelParams(r2);
        com.yy.framework.core.v.r().v(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_show").p("discoverd_group_source", String.valueOf(r2.getIndex())));
    }
}
