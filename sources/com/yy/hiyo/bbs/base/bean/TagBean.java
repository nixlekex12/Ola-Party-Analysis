package com.yy.hiyo.bbs.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.tag.TagMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagBean implements Serializable {

    @NotNull
    public static final b Companion = null;

    @NotNull
    private List<String> categoryIds;

    @NotNull
    private String createPostIcon;
    private boolean isAvailable;
    private boolean isOperation;
    private boolean isOperationalTag;

    @NotNull
    private String mActionIcon;

    @NotNull
    private String mActivityId;

    @NotNull
    private String mActivityJumpUrl;

    @NotNull
    private String mActivityTemplateName;

    @NotNull
    private String mAid;

    @Nullable
    private byte[] mBlurThumbnail;
    private boolean mCanBeShare;
    private long mCreator;

    @NotNull
    private String mDesc;
    private long mFansNum;

    @NotNull
    private String mGid;
    private boolean mHot;

    @NotNull
    private String mIcon;

    @NotNull
    private String mId;

    @NotNull
    private String mImage;
    private boolean mIsFeedShow;
    private boolean mIsFollowing;

    @NotNull
    private String mJumpUrl;
    private int mNewPost;
    private int mPass;
    private int mStatus;

    @NotNull
    private String mText;

    @NotNull
    private String mTopicId;
    private long mTotalPost;

    @NotNull
    private String mTvName;
    private int mType;
    private long mode;
    private long postCount;

    @NotNull
    private List<String> specialIds;

    @NotNull
    private String token;

    @NotNull
    private String universalJumpUrl;
    private int useCount;

    public static final class a {

        @NotNull
        private List<String> A;

        @NotNull
        private String B;

        @NotNull
        private String C;

        @NotNull
        private String D;

        @Nullable
        private byte[] E;

        @NotNull
        private String F;

        @NotNull
        private String G;

        @NotNull
        private String H;

        @NotNull
        private String I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        private boolean f907J;
        private boolean K;

        @NotNull
        private String a;

        @NotNull
        private String b;

        @NotNull
        private String c;

        @NotNull
        private String d;
        private int e;

        @NotNull
        private String f;
        private boolean g;
        private boolean h;
        private boolean i;

        @NotNull
        private String j;

        @NotNull
        private String k;

        @NotNull
        private String l;

        @NotNull
        private String m;
        private long n;
        private int o;

        @NotNull
        private String p;
        private int q;
        private long r;
        private int s;
        private long t;
        private long u;
        private boolean v;
        private boolean w;
        private int x;
        private long y;

        @NotNull
        private List<String> z;

        public a() {
            this.a = "";
            this.b = "";
            this.c = "";
            this.d = "";
            this.f = "";
            this.j = "";
            this.k = "";
            this.l = "";
            this.m = "";
            this.p = "";
            this.z = new ArrayList();
            this.A = new ArrayList();
            this.B = "";
            this.C = "";
            this.D = "";
            this.F = "";
            this.G = "";
            this.H = "";
            this.I = "";
        }

        public final boolean A() {
            return this.f907J;
        }

        @NotNull
        public final String B() {
            return this.k;
        }

        @NotNull
        public final String C() {
            return this.a;
        }

        @NotNull
        public final String D() {
            return this.c;
        }

        public final boolean E() {
            return this.K;
        }

        public final boolean F() {
            return this.v;
        }

        @NotNull
        public final String G() {
            return this.m;
        }

        public final long H() {
            return this.y;
        }

        public final int I() {
            return this.s;
        }

        public final int J() {
            return this.x;
        }

        @NotNull
        public final List<String> K() {
            return this.z;
        }

        public final int L() {
            return this.e;
        }

        @NotNull
        public final String M() {
            return this.b;
        }

        @NotNull
        public final String N() {
            return this.B;
        }

        @NotNull
        public final String O() {
            return this.f;
        }

        public final long P() {
            return this.u;
        }

        @NotNull
        public final String Q() {
            return this.F;
        }

        public final long R() {
            return this.n;
        }

        public final int S() {
            return this.q;
        }

        @NotNull
        public final String T() {
            return this.C;
        }

        public final int U() {
            return this.o;
        }

        @NotNull
        public final a V(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "gid");
            this.p = r2;
            return this;
        }

        @NotNull
        public final a W(boolean r1) {
            this.f907J = r1;
            return this;
        }

        @NotNull
        public final a X(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mIcon");
            this.k = r2;
            return this;
        }

        @NotNull
        public final a Y(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.a = r2;
            return this;
        }

        @NotNull
        public final a Z(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "image");
            this.c = r2;
            return this;
        }

        @NotNull
        public final a a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mActionIcon");
            this.l = r2;
            return this;
        }

        public final boolean a0() {
            return this.g;
        }

        @NotNull
        public final a b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "activityId");
            this.I = r2;
            return this;
        }

        @NotNull
        public final a b0(boolean r1) {
            this.K = r1;
            return this;
        }

        @NotNull
        public final a c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            this.H = r2;
            return this;
        }

        @NotNull
        public final a c0(boolean r1) {
            this.v = r1;
            return this;
        }

        @NotNull
        public final a d(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "name");
            this.G = r2;
            return this;
        }

        @NotNull
        public final a d0(boolean r1) {
            this.h = r1;
            return this;
        }

        @NotNull
        public final a e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mAid");
            this.j = r2;
            return this;
        }

        public final boolean e0() {
            return this.h;
        }

        @NotNull
        public final a f(boolean r1) {
            this.g = r1;
            return this;
        }

        public final boolean f0() {
            return this.i;
        }

        @NotNull
        public final a g(@Nullable byte[] r1) {
            this.E = r1;
            return this;
        }

        @NotNull
        public final a g0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "mJumpUrl");
            this.m = r2;
            return this;
        }

        @NotNull
        public final TagBean h() {
            return new TagBean(this, null);
        }

        @NotNull
        public final a h0(long r1) {
            this.y = r1;
            return this;
        }

        @NotNull
        public final a i(boolean r1) {
            this.w = r1;
            return this;
        }

        @NotNull
        public final a i0(int r1) {
            this.s = r1;
            return this;
        }

        @NotNull
        public final a j(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "createPostIcon");
            this.D = r2;
            return this;
        }

        @NotNull
        public final a j0(boolean r1) {
            this.i = r1;
            return this;
        }

        @NotNull
        public final a k(long r1) {
            this.r = r1;
            return this;
        }

        @NotNull
        public final a k0(int r1) {
            this.x = r1;
            return this;
        }

        @NotNull
        public final a l(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "desc");
            this.d = r2;
            return this;
        }

        @NotNull
        public final a l0(long r1) {
            this.n = r1;
            return this;
        }

        @NotNull
        public final a m(long r1) {
            this.t = r1;
            return this;
        }

        @NotNull
        public final a m0(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "specialIds");
            this.z.addAll(r2);
            return this;
        }

        @NotNull
        public final String n() {
            return this.D;
        }

        @NotNull
        public final a n0(int r1) {
            this.e = r1;
            return this;
        }

        @NotNull
        public final String o() {
            return this.p;
        }

        @NotNull
        public final a o0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "text");
            this.b = r2;
            return this;
        }

        @NotNull
        public final String p() {
            return this.l;
        }

        @NotNull
        public final a p0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "token");
            this.B = r2;
            return this;
        }

        @NotNull
        public final String q() {
            return this.I;
        }

        @NotNull
        public final a q0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "id");
            this.f = r2;
            return this;
        }

        @NotNull
        public final String r() {
            return this.H;
        }

        @NotNull
        public final a r0(long r1) {
            this.u = r1;
            return this;
        }

        @NotNull
        public final String s() {
            return this.G;
        }

        @NotNull
        public final a s0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "tvName");
            this.F = r2;
            return this;
        }

        @NotNull
        public final String t() {
            return this.j;
        }

        @NotNull
        public final a t0(int r1) {
            this.q = r1;
            return this;
        }

        @Nullable
        public final byte[] u() {
            return this.E;
        }

        @NotNull
        public final a u0(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "universalJumpUrl");
            this.C = r2;
            return this;
        }

        public final boolean v() {
            return this.w;
        }

        @NotNull
        public final a v0(int r1) {
            this.o = r1;
            return this;
        }

        @NotNull
        public final List<String> w() {
            return this.A;
        }

        public final long x() {
            return this.r;
        }

        @NotNull
        public final String y() {
            return this.d;
        }

        public final long z() {
            return this.t;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final a a() {
            return new a();
        }
    }

    static {
        Companion = new b(null);
    }

    private TagBean(a r5) {
        this.mId = "";
        this.mText = "";
        this.mImage = "";
        this.mDesc = "";
        this.mTopicId = "";
        this.mAid = "";
        this.mIcon = "";
        this.mActionIcon = "";
        this.mJumpUrl = "";
        this.mGid = "";
        this.specialIds = new ArrayList();
        this.categoryIds = new ArrayList();
        this.token = "";
        this.universalJumpUrl = "";
        this.createPostIcon = "";
        this.mTvName = "";
        this.mActivityTemplateName = "";
        this.mActivityJumpUrl = "";
        this.mActivityId = "";
        this.mId = r5.C();
        this.mText = r5.M();
        this.mImage = r5.D();
        this.mDesc = r5.y();
        this.mStatus = r5.L();
        this.mTopicId = r5.O();
        this.isAvailable = r5.a0();
        this.isOperation = r5.e0();
        this.isOperationalTag = r5.f0();
        this.mAid = r5.t();
        this.mIcon = r5.B();
        this.mActionIcon = r5.p();
        this.mJumpUrl = r5.G();
        this.postCount = Math.max(r5.R(), r5.U());
        this.useCount = r5.U();
        this.mType = r5.S();
        this.mCreator = r5.x();
        this.mNewPost = r5.I();
        this.mFansNum = r5.z();
        this.mTotalPost = r5.P();
        this.mIsFollowing = r5.F();
        this.mCanBeShare = r5.v();
        this.mPass = r5.J();
        this.mGid = r5.o();
        this.mode = r5.H();
        this.specialIds = r5.K();
        this.categoryIds = r5.w();
        this.universalJumpUrl = r5.T();
        this.token = r5.N();
        this.mBlurThumbnail = r5.u();
        this.mTvName = r5.Q();
        this.mActivityTemplateName = r5.s();
        this.mActivityJumpUrl = r5.r();
        this.mActivityId = r5.q();
        this.createPostIcon = r5.n();
        this.mHot = r5.A();
        this.mIsFeedShow = r5.E();
    }

    public /* synthetic */ TagBean(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Deprecated
    public static /* synthetic */ void getPostCount$annotations() {
    }

    @JvmStatic
    @NotNull
    public static final a newBuilder() {
        return Companion.a();
    }

    @NotNull
    public final List<String> getCategoryIds() {
        return this.categoryIds;
    }

    @NotNull
    public final String getCreatePostIcon() {
        return this.createPostIcon;
    }

    @NotNull
    public final String getMActionIcon() {
        return this.mActionIcon;
    }

    @NotNull
    public final String getMActivityId() {
        return this.mActivityId;
    }

    @NotNull
    public final String getMActivityJumpUrl() {
        return this.mActivityJumpUrl;
    }

    @NotNull
    public final String getMActivityTemplateName() {
        return this.mActivityTemplateName;
    }

    @NotNull
    public final String getMAid() {
        return this.mAid;
    }

    @Nullable
    public final byte[] getMBlurThumbnail() {
        return this.mBlurThumbnail;
    }

    public final boolean getMCanBeShare() {
        return this.mCanBeShare;
    }

    public final long getMCreator() {
        return this.mCreator;
    }

    @NotNull
    public final String getMDesc() {
        return this.mDesc;
    }

    public final long getMFansNum() {
        return this.mFansNum;
    }

    @NotNull
    public final String getMGid() {
        return this.mGid;
    }

    public final boolean getMHot() {
        return this.mHot;
    }

    @NotNull
    public final String getMIcon() {
        return this.mIcon;
    }

    @NotNull
    public final String getMId() {
        return this.mId;
    }

    @NotNull
    public final String getMImage() {
        return this.mImage;
    }

    public final boolean getMIsFeedShow() {
        return this.mIsFeedShow;
    }

    public final boolean getMIsFollowing() {
        return this.mIsFollowing;
    }

    @NotNull
    public final String getMJumpUrl() {
        return this.mJumpUrl;
    }

    public final int getMNewPost() {
        return this.mNewPost;
    }

    public final int getMPass() {
        return this.mPass;
    }

    public final int getMStatus() {
        return this.mStatus;
    }

    @NotNull
    public final String getMText() {
        return this.mText;
    }

    @NotNull
    public final String getMTopicId() {
        return this.mTopicId;
    }

    public final long getMTotalPost() {
        return this.mTotalPost;
    }

    @NotNull
    public final String getMTvName() {
        return this.mTvName;
    }

    public final int getMType() {
        return this.mType;
    }

    public final long getMode() {
        return this.mode;
    }

    public final long getPostCount() {
        return this.postCount;
    }

    @NotNull
    public final List<String> getSpecialIds() {
        return this.specialIds;
    }

    @NotNull
    public final String getTagAid() {
        if (com.yy.base.utils.r.e(this.mActivityId) == false) goto L6;
        return this.mAid;
    L6:
        return this.mActivityId;
    }

    @NotNull
    public final String getToken() {
        return this.token;
    }

    @NotNull
    public final String getUniversalJumpUrl() {
        return this.universalJumpUrl;
    }

    public final int getUseCount() {
        return this.useCount;
    }

    public final boolean isAvailable() {
        return this.isAvailable;
    }

    public final boolean isOperation() {
        return this.isOperation;
    }

    public final boolean isOperationalTag() {
        return this.isOperationalTag;
    }

    public final boolean isTagMode(@NotNull TagMode r5) {
        Intrinsics.checkNotNullParameter(r5, "model");
        if ((this.mode & ((long) r5.getValue())) != r5.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void setAvailable(boolean r1) {
        this.isAvailable = r1;
    }

    public final void setCategoryIds(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.categoryIds = r2;
    }

    public final void setCreatePostIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.createPostIcon = r2;
    }

    public final void setMActionIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mActionIcon = r2;
    }

    public final void setMActivityId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mActivityId = r2;
    }

    public final void setMActivityJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mActivityJumpUrl = r2;
    }

    public final void setMActivityTemplateName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mActivityTemplateName = r2;
    }

    public final void setMAid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mAid = r2;
    }

    public final void setMBlurThumbnail(@Nullable byte[] r1) {
        this.mBlurThumbnail = r1;
    }

    public final void setMCanBeShare(boolean r1) {
        this.mCanBeShare = r1;
    }

    public final void setMCreator(long r1) {
        this.mCreator = r1;
    }

    public final void setMDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mDesc = r2;
    }

    public final void setMFansNum(long r1) {
        this.mFansNum = r1;
    }

    public final void setMGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mGid = r2;
    }

    public final void setMHot(boolean r1) {
        this.mHot = r1;
    }

    public final void setMIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mIcon = r2;
    }

    public final void setMId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mId = r2;
    }

    public final void setMImage(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mImage = r2;
    }

    public final void setMIsFeedShow(boolean r1) {
        this.mIsFeedShow = r1;
    }

    public final void setMIsFollowing(boolean r1) {
        this.mIsFollowing = r1;
    }

    public final void setMJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mJumpUrl = r2;
    }

    public final void setMNewPost(int r1) {
        this.mNewPost = r1;
    }

    public final void setMPass(int r1) {
        this.mPass = r1;
    }

    public final void setMStatus(int r1) {
        this.mStatus = r1;
    }

    public final void setMText(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mText = r2;
    }

    public final void setMTopicId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mTopicId = r2;
    }

    public final void setMTotalPost(long r1) {
        this.mTotalPost = r1;
    }

    public final void setMTvName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mTvName = r2;
    }

    public final void setMType(int r1) {
        this.mType = r1;
    }

    public final void setMode(long r1) {
        this.mode = r1;
    }

    public final void setOperation(boolean r1) {
        this.isOperation = r1;
    }

    public final void setOperationalTag(boolean r1) {
        this.isOperationalTag = r1;
    }

    public final void setPostCount(long r1) {
        this.postCount = r1;
    }

    public final void setSpecialIds(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.specialIds = r2;
    }

    public final void setToken(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.token = r2;
    }

    public final void setUniversalJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.universalJumpUrl = r2;
    }

    public final void setUseCount(int r1) {
        this.useCount = r1;
    }

    public final void setVisited() {
        this.mNewPost = 0;
    }

    @NotNull
    public String toString() {
        if (com.yy.base.utils.g.e() == false) goto L7;
        return "TagBean(mId='" + this.mId + "', mText='" + this.mText + "', mImage='" + this.mImage + "', mDesc='" + this.mDesc + "', mStatus=" + this.mStatus + ", mTopicId='" + this.mTopicId + "', isAvailable=" + this.isAvailable + ", isOperation=" + this.isOperation + ", isOperationalTag=" + this.isOperationalTag + ", mAid='" + this.mAid + "', mIcon='" + this.mIcon + "', mActionIcon='" + this.mActionIcon + "', mJumpUrl='" + this.mJumpUrl + "', mType=" + this.mType + ", mCreator=" + this.mCreator + ", mNewPost=" + this.mNewPost + ", mFansNum=" + this.mFansNum + ", mTotalPost=" + this.mTotalPost + ", mIsFollowing=" + this.mIsFollowing + ", mCanBeShare=" + this.mCanBeShare + ", mPass=" + this.mPass + ", postCount=" + this.postCount + ", useCount=" + this.useCount + ", mHot=" + this.mHot + ", mActivityId=" + this.mActivityId + ", mIsFeedShow=" + this.mIsFeedShow + ')';
    L7:
        return this.mId;
    }
}
