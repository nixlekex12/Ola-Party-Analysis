package com.yy.hiyo.bbs.base.bean.postinfo;

import com.yy.hiyo.bbs.base.bean.f0;
import com.yy.hiyo.bbs.base.bean.j0;
import com.yy.hiyo.bbs.base.bean.r0;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.TextSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.c;
import com.yy.hiyo.bbs.base.bean.sectioninfo.d;
import com.yy.hiyo.bbs.base.bean.sectioninfo.e;
import com.yy.hiyo.bbs.base.bean.sectioninfo.f;
import com.yy.hiyo.bbs.base.bean.sectioninfo.g;
import com.yy.hiyo.bbs.base.bean.sectioninfo.h;
import com.yy.hiyo.bbs.base.bean.sectioninfo.i;
import com.yy.hiyo.bbs.base.bean.sectioninfo.j;
import com.yy.hiyo.bbs.base.bean.sectioninfo.k;
import com.yy.hiyo.bbs.base.bean.sectioninfo.l;
import com.yy.hiyo.bbs.base.bean.sectioninfo.m;
import com.yy.hiyo.bbs.base.bean.sectioninfo.p;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class CommonPostItemInfo extends BasePostInfo implements k, l, e, h, i, g, f, j {

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.a bannerSection;

    @Nullable
    private c channelPartySection;

    @Nullable
    private d familyPartySection;

    @Nullable
    private m imageSection;

    @Nullable
    private KtvSectionInfo ktvSection;

    @Nullable
    private TextSectionInfo textSection;

    @Nullable
    private VideoSectionInfo videoSection;

    public CommonPostItemInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public CommonPostItemInfo(@Nullable TextSectionInfo r1, @Nullable VideoSectionInfo r2, @Nullable m r3, @Nullable KtvSectionInfo r4, @Nullable com.yy.hiyo.bbs.base.bean.sectioninfo.a r5, @Nullable d r6, @Nullable c r7) {
        this.textSection = r1;
        this.videoSection = r2;
        this.imageSection = r3;
        this.ktvSection = r4;
        this.bannerSection = r5;
        this.familyPartySection = r6;
        this.channelPartySection = r7;
        if (r2 == null) goto L9;
        if (r5 == null) goto L6;
        Integer r8 = Integer.valueOf(r5.g());
    L7:
        r2.initVideoSize(r8);
        return;
    L6:
        r8 = null;
        goto L7
    }

    public /* synthetic */ CommonPostItemInfo(TextSectionInfo r7, VideoSectionInfo r8, m r9, KtvSectionInfo r10, com.yy.hiyo.bbs.base.bean.sectioninfo.a r11, d r12, c r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 1) == 0) goto L5;
        TextSectionInfo r16 = null;
    L7:
        if ((r14 & 2) == 0) goto L9;
        VideoSectionInfo r1 = null;
    L11:
        if ((r14 & 4) == 0) goto L13;
        m r2 = null;
    L15:
        if ((r14 & 8) == 0) goto L17;
        KtvSectionInfo r3 = null;
    L19:
        if ((r14 & 16) == 0) goto L21;
        com.yy.hiyo.bbs.base.bean.sectioninfo.a r4 = null;
    L23:
        if ((r14 & 32) == 0) goto L25;
        d r5 = null;
    L27:
        if ((r14 & 64) == 0) goto L29;
        c r17 = null;
    L30:
        this(r16, r1, r2, r3, r4, r5, r17);
        return;
    L29:
        r17 = r13;
        goto L30
    L25:
        r5 = r12;
        goto L27
    L21:
        r4 = r11;
        goto L23
    L17:
        r3 = r10;
        goto L19
    L13:
        r2 = r9;
        goto L15
    L9:
        r1 = r8;
        goto L11
    L5:
        r16 = r7;
        goto L7
    }

    @Nullable
    public final com.yy.hiyo.bbs.base.bean.sectioninfo.a getBannerSection() {
        return this.bannerSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.e
    @Nullable
    public com.yy.hiyo.bbs.base.bean.sectioninfo.a getBannerSectionInfo() {
        return this.bannerSection;
    }

    @Nullable
    public final c getChannelPartySection() {
        return this.channelPartySection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.f
    @Nullable
    public c getChannelPartySectionInfo() {
        return this.channelPartySection;
    }

    @Nullable
    public final d getFamilyPartySection() {
        return this.familyPartySection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.g
    @Nullable
    public d getFamilyPartySectionInfo() {
        return this.familyPartySection;
    }

    @Nullable
    public final m getImageSection() {
        return this.imageSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.h
    @Nullable
    public m getImageSectionInfo() {
        return this.imageSection;
    }

    @Nullable
    public final KtvSectionInfo getKtvSection() {
        return this.ktvSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.i
    @Nullable
    public KtvSectionInfo getKtvSectionInfo() {
        return this.ktvSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.j
    @Nullable
    public p getShareChannelSectionInfo() {
        BasePostInfo.e r0 = getSharedChannel();
        p r1 = null;
        if (r0 == null) goto L18;
        String r2 = getShareChannelId();
        if ((!kotlin.text.h.C(r2)) == false) goto L7;
        String r5 = r2;
    L8:
        if (r5 == null) goto L18;
        if (Intrinsics.c(r0.h(), "radio") == false) goto L16;
        String r6 = r0.a();
        String r7 = r0.h();
        long r8 = r0.b();
        String r10 = r0.d();
        String r11 = r0.e();
        boolean r12 = isShareChannelShowOff();
        boolean r13 = r0.i();
        Long r3 = (Long) r.k0(r0.f(), 0);
        if (r3 == null) goto L14;
        long r4 = r3.longValue();
    L15:
        r0 r9 = new f0(r5, r6, r7, r8, r10, r11, r12, r13, r4);
    L17:
        r1 = new p(r9);
        goto L18
    L14:
        r4 = 0;
        goto L15
    L16:
        r9 = new j0(r5, r0.a(), r0.h(), r0.f(), r0.g(), isShareChannelShowOff());
        goto L17
    L7:
        r5 = null;
    L18:
        return r1;
    }

    @Nullable
    public final TextSectionInfo getTextSection() {
        return this.textSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.k
    @Nullable
    public TextSectionInfo getTextSectionInfo() {
        return this.textSection;
    }

    @Nullable
    public final VideoSectionInfo getVideoSection() {
        return this.videoSection;
    }

    @Override // com.yy.hiyo.bbs.base.bean.sectioninfo.l
    @Nullable
    public VideoSectionInfo getVideoSectionInfo() {
        return this.videoSection;
    }

    public final void setBannerSection(@Nullable com.yy.hiyo.bbs.base.bean.sectioninfo.a r1) {
        this.bannerSection = r1;
    }

    public final void setChannelPartySection(@Nullable c r1) {
        this.channelPartySection = r1;
    }

    public final void setFamilyPartySection(@Nullable d r1) {
        this.familyPartySection = r1;
    }

    public final void setImageSection(@Nullable m r1) {
        this.imageSection = r1;
    }

    public final void setKtvSection(@Nullable KtvSectionInfo r1) {
        this.ktvSection = r1;
    }

    public final void setTextSection(@Nullable TextSectionInfo r1) {
        this.textSection = r1;
    }

    public final void setVideoSection(@Nullable VideoSectionInfo r1) {
        this.videoSection = r1;
    }
}
