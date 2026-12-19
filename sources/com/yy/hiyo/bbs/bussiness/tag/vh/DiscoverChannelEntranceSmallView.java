package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.channel.base.bean.DiscoveryChannelParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverChannelEntranceSmallView extends YYConstraintLayout {

    @Nullable
    private YYImageView d;

    @Nullable
    private YYImageView f;

    @Nullable
    private YYImageView g;

    public DiscoverChannelEntranceSmallView(@Nullable Context r3, @Nullable AttributeSet r4) {
        super(r3, r4);
        View.inflate(getContext(), R.layout.item_discover_people_channel_small_entrance, this);
        this.d = (YYImageView) findViewById(R.id.img0);
        this.f = (YYImageView) findViewById(R.id.img1);
        this.g = (YYImageView) findViewById(R.id.img2);
        setOnClickListener(new j1(this));
        com.yy.hiyo.bbs.base.service.f r5 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r5 == null) goto L6;
        com.yy.hiyo.bbs.base.service.f.a.b(r5, new AnonymousClass2(this), null, 2, null);
        return;
    }

    public DiscoverChannelEntranceSmallView(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        View.inflate(getContext(), R.layout.item_discover_people_channel_small_entrance, this);
        this.d = (YYImageView) findViewById(R.id.img0);
        this.f = (YYImageView) findViewById(R.id.img1);
        this.g = (YYImageView) findViewById(R.id.img2);
        setOnClickListener(new j1(this));
        com.yy.hiyo.bbs.base.service.f r5 = (com.yy.hiyo.bbs.base.service.f) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.f.class);
        if (r5 == null) goto L6;
        com.yy.hiyo.bbs.base.service.f.a.b(r5, new AnonymousClass2(this), null, 2, null);
        return;
    }

    public static /* synthetic */ void r3(DiscoverChannelEntranceSmallView r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(DiscoverChannelEntranceSmallView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.t3();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void t3() {
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.b.g;
        DiscoveryChannelParams.From r2 = DiscoveryChannelParams.From.HOME_DISCOVER_PEOPLE;
        r0.obj = new DiscoveryChannelParams(r2);
        com.yy.framework.core.v.r().v(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_show").p("discoverd_group_source", String.valueOf(r2.getIndex())));
    }

    public final void u3(@Nullable List<String> r9) {
        if (r9 != null) goto L4;
    L40:
        com.yy.weight.extensions.k.E(this);
        return;
    L4:
        if (r9.isEmpty() == true) goto L40;
        com.yy.weight.extensions.k.Y(this);
        if (r9.size() <= 0) goto L30;
        com.yy.base.imageloader.g.Q(this.d, CommonExtensionsKt.C(r9.get(0), 27, 27, false, 4, null));
        YYImageView r0 = this.d;
        if (r0 == null) goto L12;
        com.yy.weight.extensions.k.Y(r0);
    L12:
        if (r9.size() <= 1) goto L24;
        com.yy.base.imageloader.g.Q(this.f, CommonExtensionsKt.C(r9.get(1), 27, 27, false, 4, null));
        YYImageView r1 = this.f;
        if (r1 == null) goto L17;
        com.yy.weight.extensions.k.Y(r1);
    L17:
        if (r9.size() <= 2) goto L21;
        com.yy.base.imageloader.g.Q(this.g, CommonExtensionsKt.C(r9.get(2), 27, 27, false, 4, null));
        YYImageView r10 = this.g;
        if (r10 == null) goto L42;
        com.yy.weight.extensions.k.Y(r10);
        return;
    L42:
        return;
    L21:
        YYImageView r11 = this.g;
        if (r11 == null) goto L44;
    L38:
        com.yy.weight.extensions.k.E(r11);
        return;
    L44:
        return;
    L24:
        YYImageView r12 = this.f;
        if (r12 == null) goto L27;
        com.yy.weight.extensions.k.E(r12);
    L27:
        r11 = this.g;
        if (r11 != null) goto L38;
        return;
    L30:
        YYImageView r13 = this.d;
        if (r13 == null) goto L33;
        com.yy.weight.extensions.k.E(r13);
    L33:
        YYImageView r14 = this.f;
        if (r14 == null) goto L36;
        com.yy.weight.extensions.k.E(r14);
    L36:
        r11 = this.g;
        if (r11 != null) goto L38;
    }
}
