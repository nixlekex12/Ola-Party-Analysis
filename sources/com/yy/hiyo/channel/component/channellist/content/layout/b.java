package com.yy.hiyo.channel.component.channellist.content.layout;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.subpage.databinding.g;
import com.yy.weight.YYPlaceHolderView;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class b extends YYConstraintLayout {

    @NotNull
    public static final a s = null;

    @NotNull
    private com.yy.hiyo.channel.component.channellist.template.a d;

    @Nullable
    private YYTextView f;

    @Nullable
    private YYImageView g;

    @Nullable
    private SVGAImageView h;

    @Nullable
    private ConstraintLayout i;

    @Nullable
    private YYPlaceHolderView j;

    @Nullable
    private YYPlaceHolderView k;

    @NotNull
    private final List<Object> l;

    @NotNull
    private final j m;

    @Nullable
    private Function2<? super com.yy.hiyo.channel.module.selectgroup.data.a, ? super Boolean, Unit> n;

    @NotNull
    private final List<com.yy.hiyo.channel.module.selectgroup.data.a> o;

    @NotNull
    private final j p;

    @NotNull
    private final j q;

    @NotNull
    private final j r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        s = new a(null);
    }

    private final f getChannelListAdapter() {
        return (f) this.p.getValue();
    }

    private final CommonContentLayout$onScrollListener$2.a getOnScrollListener() {
        return (CommonContentLayout$onScrollListener$2.a) this.r.getValue();
    }

    private final com.yy.appbase.animation.c getScaleAnimationAdapter() {
        return (com.yy.appbase.animation.c) this.q.getValue();
    }

    public static final /* synthetic */ f r3(b r0) {
        return r0.getChannelListAdapter();
    }

    public static final /* synthetic */ List s3(b r0) {
        return r0.o;
    }

    public static final /* synthetic */ com.yy.appbase.animation.c t3(b r0) {
        return r0.getScaleAnimationAdapter();
    }

    @NotNull
    protected final f getAdapter() {
        return (f) this.m.getValue();
    }

    @Nullable
    protected final ConstraintLayout getClTitle() {
        return this.i;
    }

    @NotNull
    public final g getCommonContentBinding() {
        return null;
    }

    @Nullable
    protected final YYPlaceHolderView getContentPlaceHolder() {
        return this.k;
    }

    @NotNull
    protected final List<Object> getDataList() {
        return this.l;
    }

    @Nullable
    protected final YYImageView getIvIconTitle() {
        return this.g;
    }

    @Nullable
    public final Function2<com.yy.hiyo.channel.module.selectgroup.data.a, Boolean, Unit> getOnChannelItemClick() {
        return this.n;
    }

    @Nullable
    protected final YYPlaceHolderView getPlaceHolder() {
        return this.j;
    }

    @Nullable
    protected final SVGAImageView getSvgaGuide() {
        return this.h;
    }

    @NotNull
    public final com.yy.hiyo.channel.component.channellist.template.a getTemplateListener() {
        return this.d;
    }

    @Nullable
    protected final YYTextView getTvTitle() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        throw null;
    }

    public final void setCanAnim(boolean r2) {
        getScaleAnimationAdapter().x(r2);
    }

    protected final void setClTitle(@Nullable ConstraintLayout r1) {
        this.i = r1;
    }

    protected final void setContentPlaceHolder(@Nullable YYPlaceHolderView r1) {
        this.k = r1;
    }

    protected final void setIvIconTitle(@Nullable YYImageView r1) {
        this.g = r1;
    }

    public final void setOnChannelItemClick(@Nullable Function2<? super com.yy.hiyo.channel.module.selectgroup.data.a, ? super Boolean, Unit> r1) {
        this.n = r1;
    }

    protected final void setPlaceHolder(@Nullable YYPlaceHolderView r1) {
        this.j = r1;
    }

    protected final void setSvgaGuide(@Nullable SVGAImageView r1) {
        this.h = r1;
    }

    public final void setTemplateListener(@NotNull com.yy.hiyo.channel.component.channellist.template.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        throw null;
    }

    protected final void setTvTitle(@Nullable YYTextView r1) {
        this.f = r1;
    }
}
