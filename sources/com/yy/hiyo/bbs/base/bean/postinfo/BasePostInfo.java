package com.yy.hiyo.bbs.base.bean.postinfo;

import biz.PluginInfo;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.recommend.bean.k;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.e0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.AlbumInfo;
import net.ihago.bbs.srv.mgr.ChannelAct;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class BasePostInfo implements e0, Serializable {

    @NotNull
    private String activityId;

    @Nullable
    private List<AlbumInfo> albumList;
    private boolean canJumpToLocation;

    @Nullable
    private ChannelAct channelAct;

    @Nullable
    private String cid;

    @Nullable
    private Long createTime;

    @Nullable
    private String creatorAvatar;

    @Nullable
    private String creatorBirthday;

    @Nullable
    private String creatorCountry;

    @Nullable
    private Long creatorLastLoginTime;

    @Nullable
    private String creatorNick;

    @Nullable
    private Integer creatorSex;

    @Nullable
    private Integer creatorTagBoardRank;

    @Nullable
    private Long creatorUid;

    @Nullable
    private String creatorVip;

    @Nullable
    private String distance;

    @Nullable
    private Integer existStatus;

    @Nullable
    private b extData;

    @Nullable
    private a extUserData;

    @Nullable
    private String familyCid;

    @Nullable
    private c familyGroupData;
    private boolean isQualityComment;
    private boolean isShareChannelShowOff;

    @NotNull
    private String jumpUrl;

    @Nullable
    private k ktvData;

    @Nullable
    private Float latitude;

    @Nullable
    private Long likeCnt;
    private boolean liked;

    @Nullable
    private List<? extends UserInfoKS> likedUsers;

    @Nullable
    private String listTopicId;

    @Nullable
    private String location;

    @Nullable
    private Float longitude;

    @Nullable
    private String mCertificationIcon;

    @Nullable
    private String mCertificationJump;

    @Nullable
    private String mCertificationName;
    private boolean mIsSecondPost;
    private boolean mIsSecondPostShowGuildAnimIng;

    @Nullable
    private ArrayList<TagBean> mTags;

    @Nullable
    private Long modifyTime;

    @Nullable
    private d optDetail;

    @Nullable
    private String parentId;

    @Nullable
    private PluginInfo pluginInfo;

    @Nullable
    private String postId;

    @Nullable
    private Integer postType;

    @Nullable
    private Integer publishStatus;

    @Nullable
    private List<? extends BasePostInfo> qualityComments;

    @Nullable
    private RelationInfo relation;

    @Nullable
    private Long replyCnt;

    @Nullable
    private ArrayList<BasePostInfo> replys;
    private int requestSource;

    @Nullable
    private String rootId;

    @NotNull
    private String shareChannelId;

    @Nullable
    private e sharedChannel;
    private boolean showCommentLine;

    @Nullable
    private Integer source;

    @Nullable
    private String title;

    @Nullable
    private String token;
    private int verifyStatus;

    @Nullable
    private String viewCnt;
    private int visibility;

    public static final class a {
        private final boolean a;
        private final long b;
        private final long c;
        private final boolean d;

        public a(boolean r1, long r2, long r4, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r6;
        }

        public final boolean a() {
            return this.d;
        }

        public final boolean b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L20;
            return false;
        L20:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = 1;
            ?? r2 = r0;
            if (r0 == false) goto L5;
            r2 = 1;
        L5:
            int r3 = ((((r2 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
            boolean r4 = this.d;
            if (r4 == true) goto L10;
            r1 = r4;
        L10:
            return r3 + r1;
        }

        @NotNull
        public String toString() {
            return "ExtUserData(isMusicMaster=" + this.a + ", musicCount=" + this.b + ", likeCount=" + this.c + ", online=" + this.d + ')';
        }
    }

    public static final class b {

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        private final boolean c;
        private boolean d;
        private boolean e;
        private boolean f;

        public b(@NotNull String r2, @NotNull String r3, boolean r4, boolean r5, boolean r6, boolean r7) {
            Intrinsics.checkNotNullParameter(r2, "imageUrl");
            Intrinsics.checkNotNullParameter(r3, "text");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        public final boolean c() {
            return this.e;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            if (this.a.length() <= 0) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == true) goto L8;
        L13:
            return false;
        L8:
            if (this.b.length() <= 0) goto L10;
            boolean r1 = true;
        L11:
            if (r1 == false) goto L13;
            return true;
        L10:
            r1 = false;
            goto L11
        L5:
            r0 = false;
            goto L6
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L21;
            return false;
        L21:
            if (this.e == r6.e) goto L24;
            return false;
        L24:
            if (this.f == r6.f) goto L26;
            return false;
        L26:
            return true;
        }

        public final boolean f() {
            return this.f;
        }

        public final boolean g() {
            return this.c;
        }

        public final void h(boolean r1) {
            this.e = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
            boolean r1 = this.c;
            ?? r2 = 1;
            ?? r3 = r1;
            if (r1 == false) goto L5;
            r3 = 1;
        L5:
            int r4 = (r0 + r3) * 31;
            boolean r5 = this.d;
            ?? r6 = r5;
            if (r5 == false) goto L8;
            r6 = 1;
        L8:
            int r7 = (r4 + r6) * 31;
            boolean r8 = this.e;
            ?? r9 = r8;
            if (r8 == false) goto L11;
            r9 = 1;
        L11:
            int r10 = (r7 + r9) * 31;
            boolean r11 = this.f;
            if (r11 == true) goto L16;
            r2 = r11;
        L16:
            return r10 + r2;
        }

        public final void i(boolean r1) {
            this.d = r1;
        }

        @NotNull
        public String toString() {
            return "ExtraData(imageUrl=" + this.a + ", text=" + this.b + ", isTop=" + this.c + ", isChannelPostTop=" + this.d + ", isChannelPostDigest=" + this.e + ", isTagPostDigest=" + this.f + ')';
        }
    }

    public static final class c {

        @NotNull
        private final String a;

        @NotNull
        private final String b;

        @NotNull
        private final String c;

        @NotNull
        private final List<String> d;
        private final long e;

        public c(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull List<String> r5, long r6) {
            Intrinsics.checkNotNullParameter(r2, "avatar");
            Intrinsics.checkNotNullParameter(r3, "name");
            Intrinsics.checkNotNullParameter(r4, "text");
            Intrinsics.checkNotNullParameter(r5, "usersAvatar");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final long b() {
            return this.e;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        @NotNull
        public final String d() {
            return this.c;
        }

        @NotNull
        public final List<String> e() {
            return this.d;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof c) == true) goto L8;
            return false;
        L8:
            c r9 = (c) r8;
            if (Intrinsics.c(this.a, r9.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r9.d) == true) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L23;
            return false;
        L23:
            return true;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
        }

        @NotNull
        public String toString() {
            return "FamilyGroupData(avatar=" + this.a + ", name=" + this.b + ", text=" + this.c + ", usersAvatar=" + this.d + ", members=" + this.e + ')';
        }
    }

    public static final class d {
        private final int a;
        private final long b;

        @NotNull
        private final String c;

        @NotNull
        private final List<String> d;

        @NotNull
        private final List<String> e;

        @NotNull
        private final String f;
        private final boolean g;

        public d(int r2, long r3, @NotNull String r5, @NotNull List<String> r6, @NotNull List<String> r7, @NotNull String r8, boolean r9) {
            Intrinsics.checkNotNullParameter(r5, "tonality");
            Intrinsics.checkNotNullParameter(r6, "firstCategory");
            Intrinsics.checkNotNullParameter(r7, "secondCategory");
            Intrinsics.checkNotNullParameter(r8, "distributionStatus");
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.e = r7;
            this.f = r8;
            this.g = r9;
        }

        @NotNull
        public final String a() {
            return this.f;
        }

        @NotNull
        public final List<String> b() {
            return this.d;
        }

        public final long c() {
            return this.b;
        }

        @NotNull
        public final List<String> d() {
            return this.e;
        }

        public final int e() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof d) == true) goto L8;
            return false;
        L8:
            d r9 = (d) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r9.d) == true) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r9.e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r9.f) == true) goto L27;
            return false;
        L27:
            if (this.g == r9.g) goto L29;
            return false;
        L29:
            return true;
        }

        @NotNull
        public final String f() {
            return this.c;
        }

        public final boolean g() {
            return this.g;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12, types: [int] */
        /* JADX WARN: Type inference failed for: r1v11, types: [int] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        public int hashCode() {
            int r0 = ((((((((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
            boolean r1 = this.g;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        @NotNull
        public String toString() {
            return "OperationDetail{source=" + this.a + ", markTime=" + this.b + ", tonality=" + this.c + ", firstCategory=" + this.d + ", secondCategory=" + this.e + ", distributionStatus=" + this.f + ",isWhiteUser=" + this.g + '}';
        }
    }

    public static final class e {

        @NotNull
        private final String a;

        @NotNull
        private final List<Long> b;
        private final int c;
        private final int d;
        private final int e;

        @NotNull
        private final String f;

        @NotNull
        private final String g;

        @NotNull
        private final String h;

        @NotNull
        private final String i;

        @NotNull
        private final String j;
        private final long k;
        private final boolean l;

        public e(@NotNull String r2, @NotNull List<Long> r3, int r4, int r5, int r6, @NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10, @NotNull String r11, long r12, boolean r14) {
            Intrinsics.checkNotNullParameter(r2, "channelName");
            Intrinsics.checkNotNullParameter(r3, "memberUids");
            Intrinsics.checkNotNullParameter(r7, "pluginId");
            Intrinsics.checkNotNullParameter(r8, "coverUrl");
            Intrinsics.checkNotNullParameter(r9, "songTitle");
            Intrinsics.checkNotNullParameter(r10, "singerName");
            Intrinsics.checkNotNullParameter(r11, "liveStreamUrl");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
            this.h = r9;
            this.i = r10;
            this.j = r11;
            this.k = r12;
            this.l = r14;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final long b() {
            return this.k;
        }

        public final int c() {
            return this.c;
        }

        @NotNull
        public final String d() {
            return this.g;
        }

        @NotNull
        public final String e() {
            return this.j;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof e) == true) goto L8;
            return false;
        L8:
            e r9 = (e) r8;
            if (Intrinsics.c(this.a, r9.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r9.f) == true) goto L27;
            return false;
        L27:
            if (Intrinsics.c(this.g, r9.g) == true) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.h, r9.h) == true) goto L33;
            return false;
        L33:
            if (Intrinsics.c(this.i, r9.i) == true) goto L36;
            return false;
        L36:
            if (Intrinsics.c(this.j, r9.j) == true) goto L39;
            return false;
        L39:
            if (this.k == r9.k) goto L42;
            return false;
        L42:
            if (this.l == r9.l) goto L44;
            return false;
        L44:
            return true;
        }

        @NotNull
        public final List<Long> f() {
            return this.b;
        }

        public final int g() {
            return this.d;
        }

        @NotNull
        public final String h() {
            return this.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v23, types: [int] */
        /* JADX WARN: Type inference failed for: r1v18, types: [int] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20 */
        public int hashCode() {
            int r0 = ((((((((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.k)) * 31;
            boolean r1 = this.l;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        public final boolean i() {
            return this.l;
        }

        @NotNull
        public String toString() {
            return "PostChannelInfo(channelName=" + this.a + ", memberUids=" + this.b + ", channelStatus=" + this.c + ", onlineNum=" + this.d + ", pluginType=" + this.e + ", pluginId=" + this.f + ", coverUrl=" + this.g + ", songTitle=" + this.h + ", singerName=" + this.i + ", liveStreamUrl=" + this.j + ", channelOwnerUid=" + this.k + ", isCarousel=" + this.l + ')';
        }
    }

    public BasePostInfo() {
        this.publishStatus = 3;
        this.activityId = "";
        this.jumpUrl = "";
        this.canJumpToLocation = true;
        this.shareChannelId = "";
        this.isShareChannelShowOff = true;
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    @Nullable
    public final List<AlbumInfo> getAlbumList() {
        return this.albumList;
    }

    public final boolean getCanJumpToLocation() {
        return this.canJumpToLocation;
    }

    @Nullable
    public final ChannelAct getChannelAct() {
        return this.channelAct;
    }

    @Nullable
    public final String getCid() {
        return this.cid;
    }

    @Nullable
    public final Long getCreateTime() {
        return this.createTime;
    }

    @Nullable
    public final String getCreatorAvatar() {
        return this.creatorAvatar;
    }

    @Nullable
    public final String getCreatorBirthday() {
        return this.creatorBirthday;
    }

    @Nullable
    public final String getCreatorCountry() {
        return this.creatorCountry;
    }

    @Nullable
    public final Long getCreatorLastLoginTime() {
        return this.creatorLastLoginTime;
    }

    @Nullable
    public final String getCreatorNick() {
        return this.creatorNick;
    }

    @Nullable
    public final Integer getCreatorSex() {
        return this.creatorSex;
    }

    @Nullable
    public final Integer getCreatorTagBoardRank() {
        return this.creatorTagBoardRank;
    }

    @Nullable
    public final Long getCreatorUid() {
        return this.creatorUid;
    }

    @Nullable
    public final String getCreatorVip() {
        return this.creatorVip;
    }

    @Nullable
    public final String getDistance() {
        return this.distance;
    }

    @Nullable
    public final Integer getExistStatus() {
        return this.existStatus;
    }

    @Nullable
    public final b getExtData() {
        return this.extData;
    }

    @Nullable
    public final a getExtUserData() {
        return this.extUserData;
    }

    @Nullable
    public final String getFamilyCid() {
        return this.familyCid;
    }

    @Nullable
    public final c getFamilyGroupData() {
        return this.familyGroupData;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final k getKtvData() {
        return this.ktvData;
    }

    @Nullable
    public final Float getLatitude() {
        return this.latitude;
    }

    @Nullable
    public final Long getLikeCnt() {
        return this.likeCnt;
    }

    public final boolean getLiked() {
        return this.liked;
    }

    @Nullable
    public final List<UserInfoKS> getLikedUsers() {
        return this.likedUsers;
    }

    @Nullable
    public final String getListTopicId() {
        return this.listTopicId;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final Float getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final String getMCertificationIcon() {
        return this.mCertificationIcon;
    }

    @Nullable
    public final String getMCertificationJump() {
        return this.mCertificationJump;
    }

    @Nullable
    public final String getMCertificationName() {
        return this.mCertificationName;
    }

    public final boolean getMIsSecondPost() {
        return this.mIsSecondPost;
    }

    public final boolean getMIsSecondPostShowGuildAnimIng() {
        return this.mIsSecondPostShowGuildAnimIng;
    }

    @Nullable
    public final ArrayList<TagBean> getMTags() {
        return this.mTags;
    }

    @Nullable
    public final Long getModifyTime() {
        return this.modifyTime;
    }

    @Nullable
    public final d getOptDetail() {
        return this.optDetail;
    }

    @Nullable
    public final String getParentId() {
        return this.parentId;
    }

    @Nullable
    public final PluginInfo getPluginInfo() {
        return this.pluginInfo;
    }

    @Nullable
    public final String getPostId() {
        return this.postId;
    }

    @NotNull
    public final String getPostTagActid() {
        ArrayList<TagBean> r0 = this.mTags;
        if (r0 == null) goto L8;
        TagBean r1 = (TagBean) r.k0(r0, 0);
        if (r1 == null) goto L8;
        String r2 = r1.getTagAid();
        if (r2 == null) goto L8;
        return r2;
    L8:
        return "";
    }

    @Nullable
    public final Integer getPostType() {
        return this.postType;
    }

    @Nullable
    public final Integer getPublishStatus() {
        return this.publishStatus;
    }

    @Nullable
    public final List<BasePostInfo> getQualityComments() {
        return this.qualityComments;
    }

    @Nullable
    public final RelationInfo getRelation() {
        return this.relation;
    }

    @Nullable
    public final Long getReplyCnt() {
        return this.replyCnt;
    }

    @Nullable
    public final ArrayList<BasePostInfo> getReplys() {
        return this.replys;
    }

    public final int getRequestSource() {
        return this.requestSource;
    }

    @Nullable
    public final String getRootId() {
        return this.rootId;
    }

    @NotNull
    public final String getShareChannelId() {
        return this.shareChannelId;
    }

    @Nullable
    public final e getSharedChannel() {
        return this.sharedChannel;
    }

    public final boolean getShowCommentLine() {
        return this.showCommentLine;
    }

    @Nullable
    public final Integer getSource() {
        return this.source;
    }

    @NotNull
    public final String getTagId() {
        ArrayList<TagBean> r0 = this.mTags;
        if (r0 == null) goto L8;
        TagBean r1 = (TagBean) r.k0(r0, 0);
        if (r1 == null) goto L8;
        String r2 = r1.getMId();
        if (r2 == null) goto L8;
        return r2;
    L8:
        return "";
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getToken() {
        return this.token;
    }

    public final int getVerifyStatus() {
        return this.verifyStatus;
    }

    @Nullable
    public final String getViewCnt() {
        return this.viewCnt;
    }

    public final int getVisibility() {
        return this.visibility;
    }

    public final boolean isQualityComment() {
        return this.isQualityComment;
    }

    public final boolean isShareChannelShowOff() {
        return this.isShareChannelShowOff;
    }

    public final void setActivityId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.activityId = r2;
    }

    public final void setAlbumList(@Nullable List<AlbumInfo> r1) {
        this.albumList = r1;
    }

    public final void setCanJumpToLocation(boolean r1) {
        this.canJumpToLocation = r1;
    }

    public final void setChannelAct(@Nullable ChannelAct r1) {
        this.channelAct = r1;
    }

    public final void setCid(@Nullable String r1) {
        this.cid = r1;
    }

    public final void setCreateTime(@Nullable Long r1) {
        this.createTime = r1;
    }

    public final void setCreatorAvatar(@Nullable String r1) {
        this.creatorAvatar = r1;
    }

    public final void setCreatorBirthday(@Nullable String r1) {
        this.creatorBirthday = r1;
    }

    public final void setCreatorCountry(@Nullable String r1) {
        this.creatorCountry = r1;
    }

    public final void setCreatorLastLoginTime(@Nullable Long r1) {
        this.creatorLastLoginTime = r1;
    }

    public final void setCreatorNick(@Nullable String r1) {
        this.creatorNick = r1;
    }

    public final void setCreatorSex(@Nullable Integer r1) {
        this.creatorSex = r1;
    }

    public final void setCreatorTagBoardRank(@Nullable Integer r1) {
        this.creatorTagBoardRank = r1;
    }

    public final void setCreatorUid(@Nullable Long r1) {
        this.creatorUid = r1;
    }

    public final void setCreatorVip(@Nullable String r1) {
        this.creatorVip = r1;
    }

    public final void setDistance(@Nullable String r1) {
        this.distance = r1;
    }

    public final void setExistStatus(@Nullable Integer r1) {
        this.existStatus = r1;
    }

    public final void setExtData(@Nullable b r1) {
        this.extData = r1;
    }

    public final void setExtUserData(@Nullable a r1) {
        this.extUserData = r1;
    }

    public final void setFamilyCid(@Nullable String r1) {
        this.familyCid = r1;
    }

    public final void setFamilyGroupData(@Nullable c r1) {
        this.familyGroupData = r1;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setKtvData(@Nullable k r1) {
        this.ktvData = r1;
    }

    public final void setLatitude(@Nullable Float r1) {
        this.latitude = r1;
    }

    public final void setLikeCnt(@Nullable Long r1) {
        this.likeCnt = r1;
    }

    public final void setLiked(boolean r1) {
        this.liked = r1;
    }

    public final void setLikedUsers(@Nullable List<? extends UserInfoKS> r1) {
        this.likedUsers = r1;
    }

    public final void setListTopicId(@Nullable String r1) {
        this.listTopicId = r1;
    }

    public final void setLocation(@Nullable String r1) {
        this.location = r1;
    }

    public final void setLongitude(@Nullable Float r1) {
        this.longitude = r1;
    }

    public final void setMCertificationIcon(@Nullable String r1) {
        this.mCertificationIcon = r1;
    }

    public final void setMCertificationJump(@Nullable String r1) {
        this.mCertificationJump = r1;
    }

    public final void setMCertificationName(@Nullable String r1) {
        this.mCertificationName = r1;
    }

    public final void setMIsSecondPost(boolean r1) {
        this.mIsSecondPost = r1;
    }

    public final void setMIsSecondPostShowGuildAnimIng(boolean r1) {
        this.mIsSecondPostShowGuildAnimIng = r1;
    }

    public final void setMTags(@Nullable ArrayList<TagBean> r1) {
        this.mTags = r1;
    }

    public final void setModifyTime(@Nullable Long r1) {
        this.modifyTime = r1;
    }

    public final void setOptDetail(@Nullable d r1) {
        this.optDetail = r1;
    }

    public final void setParentId(@Nullable String r1) {
        this.parentId = r1;
    }

    public final void setPluginInfo(@Nullable PluginInfo r1) {
        this.pluginInfo = r1;
    }

    public final void setPostId(@Nullable String r1) {
        this.postId = r1;
    }

    public final void setPostType(@Nullable Integer r1) {
        this.postType = r1;
    }

    public final void setPublishStatus(@Nullable Integer r1) {
        this.publishStatus = r1;
    }

    public final void setQualityComment(boolean r1) {
        this.isQualityComment = r1;
    }

    public final void setQualityComments(@Nullable List<? extends BasePostInfo> r1) {
        this.qualityComments = r1;
    }

    public final void setRelation(@Nullable RelationInfo r1) {
        this.relation = r1;
    }

    public final void setReplyCnt(@Nullable Long r1) {
        this.replyCnt = r1;
    }

    public final void setReplys(@Nullable ArrayList<BasePostInfo> r1) {
        this.replys = r1;
    }

    public final void setRequestSource(int r1) {
        this.requestSource = r1;
    }

    public final void setRootId(@Nullable String r1) {
        this.rootId = r1;
    }

    public final void setShareChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.shareChannelId = r2;
    }

    public final void setShareChannelShowOff(boolean r1) {
        this.isShareChannelShowOff = r1;
    }

    public final void setSharedChannel(@Nullable e r1) {
        this.sharedChannel = r1;
    }

    public final void setShowCommentLine(boolean r1) {
        this.showCommentLine = r1;
    }

    public final void setSource(@Nullable Integer r1) {
        this.source = r1;
    }

    public final void setTitle(@Nullable String r1) {
        this.title = r1;
    }

    public final void setToken(@Nullable String r1) {
        this.token = r1;
    }

    public final void setVerifyStatus(int r1) {
        this.verifyStatus = r1;
    }

    public final void setViewCnt(@Nullable String r1) {
        this.viewCnt = r1;
    }

    public final void setVisibility(int r1) {
        this.visibility = r1;
    }

    @NotNull
    public String toString() {
        return "BasePostInfo{postId=" + this.postId + ", rootId=" + this.rootId + ", parentId=" + this.parentId + ", postType=" + this.postType + ", publishStatus=" + this.publishStatus + ", creatorUid=" + this.creatorUid + ", creatorNick=" + this.creatorNick + ", creatorAvatar=" + this.creatorAvatar + ", mTags=" + this.mTags + ", existStatus=" + this.existStatus + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", location=" + this.location + ", createTime=" + this.createTime + ", modifyTime=" + this.modifyTime + ", replyCnt=" + this.replyCnt + ", likeCnt=" + this.likeCnt + ", viewCnt=" + this.viewCnt + ", liked=" + this.liked + ", replys=" + this.replys + "), namespace=" + this.activityId + ", jumpUrl=" + this.jumpUrl + ", token=" + this.token + ", optDetail=" + this.optDetail + '}';
    }
}
