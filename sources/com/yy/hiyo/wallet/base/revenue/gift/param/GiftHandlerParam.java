package com.yy.hiyo.wallet.base.revenue.gift.param;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.wallet.base.revenue.gift.event.IShowGiftInterceptor;
import com.yy.hiyo.wallet.base.revenue.gift.event.d;
import com.yy.hiyo.wallet.base.revenue.gift.event.f;
import com.yy.hiyo.wallet.base.revenue.gift.event.g;

/* JADX INFO: loaded from: classes9.dex */
public class GiftHandlerParam extends e {
    public static int SCENE_2D = 1;
    public static int SCENE_3D = 2;
    public static int SCENE_IM = 3;
    private String cvid;

    @NonNull
    private final long mAnchorUid;

    @NonNull
    private final d mBehavior;
    private com.yy.hiyo.wallet.base.revenue.gift.event.a mBigEffectGiftListener;

    @KvoFieldAnnotation(name = "mChannelId")
    private int mChannelId;
    private int mCurrencyType;
    private com.yy.hiyo.wallet.base.revenue.prop.bean.b mExpand;
    private GiftFlashLocation mFlashLocation;
    private String mGameId;

    @Nullable
    private final g mGiftListener;

    @Nullable
    private final f mLifecycle;
    private final String mRecommendToken;

    @NonNull
    private final String mRoomId;
    private com.yy.hiyo.wallet.base.action.c mRoomTag;

    @Nullable
    private final IShowGiftInterceptor mShowInterceptor;
    private final String mSubId;

    @NonNull
    private final String mTopId;

    @NonNull
    public final int scene;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int a;
        private f b;
        private g c;
        private com.yy.hiyo.wallet.base.revenue.gift.event.a d;
        private d e;
        private IShowGiftInterceptor f;
        private String g;
        private String h;
        private long i;
        private int j;
        private GiftFlashLocation k;
        private com.yy.hiyo.wallet.base.action.c l;
        private String m;
        private String n;
        private String o;
        private com.yy.hiyo.wallet.base.revenue.prop.bean.b p;
        private int q;

        class a implements Runnable {
            final /* synthetic */ IllegalArgumentException a;
            final /* synthetic */ b b;

            a(b r1, IllegalArgumentException r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.utils.g.e() == false) goto L12;
                boolean r0 = d1.g("pageautoswitch", false);
                boolean r1 = d1.g("pageautovoiceswitch", false);
                if (r0 == true) goto L10;
                if (r1 == false) goto L9;
                return;
            L9:
                throw this.a;
            L10:
                return;
            L12:
                throw this.a;
            }
        }

        private b(int r1) {
            this.a = r1;
        }

        /* synthetic */ b(int r1, a r2) {
            this(r1);
        }

        static /* synthetic */ int a(b r0) {
            return r0.a;
        }

        static /* synthetic */ f b(b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.j;
        }

        static /* synthetic */ String d(b r0) {
            return r0.m;
        }

        static /* synthetic */ String e(b r0) {
            return r0.n;
        }

        static /* synthetic */ String f(b r0) {
            return r0.o;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.revenue.gift.event.a g(b r0) {
            return r0.d;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.revenue.prop.bean.b h(b r0) {
            return r0.p;
        }

        static /* synthetic */ int i(b r0) {
            return r0.q;
        }

        static /* synthetic */ g j(b r0) {
            return r0.c;
        }

        static /* synthetic */ d k(b r0) {
            return r0.e;
        }

        static /* synthetic */ IShowGiftInterceptor l(b r0) {
            return r0.f;
        }

        static /* synthetic */ String m(b r0) {
            return r0.g;
        }

        static /* synthetic */ String n(b r0) {
            return r0.h;
        }

        static /* synthetic */ long o(b r2) {
            return r2.i;
        }

        static /* synthetic */ GiftFlashLocation p(b r0) {
            return r0.k;
        }

        static /* synthetic */ com.yy.hiyo.wallet.base.action.c q(b r0) {
            return r0.l;
        }

        private void w(b r5) {
            if (r5 != null) goto L5;
            String r6 = "GiftHandlerParam can not be null";
        L19:
            if (r6 == null) goto L22;
            m.d("GiftHandlerParam", r6, new Object[0]);
            u.W(new a(this, new IllegalArgumentException(r6)));
            return;
        L22:
            return;
        L5:
            if (TextUtils.isEmpty(r5.g) == false) goto L8;
            r6 = "GiftHandlerParam with roomId can not be empty";
            goto L19
        L8:
            if (r5.e != null) goto L11;
            r6 = "GiftHandlerParam with IGiftBehavior can not be null";
            goto L19
        L11:
            if (this.j > 0) goto L14;
            r6 = "GiftHandlerParam with channelId is illegal";
            goto L19
        L14:
            if (this.i <= 0) goto L16;
        L18:
            r6 = null;
            goto L19
        L16:
            if (com.yy.base.utils.g.e() == false) goto L18;
            r6 = "GiftHandlerParam with anchorUid is illegal";
            goto L19
        }

        public b A(f r1) {
            this.b = r1;
            return this;
        }

        public b B(g r1) {
            this.c = r1;
            return this;
        }

        public b C(String r1) {
            this.o = r1;
            return this;
        }

        public b D(String r1) {
            this.g = r1;
            return this;
        }

        public b E(com.yy.hiyo.wallet.base.action.c r1) {
            this.l = r1;
            return this;
        }

        public b F(IShowGiftInterceptor r1) {
            this.f = r1;
            return this;
        }

        public b G(String r1) {
            this.n = r1;
            return this;
        }

        public b H(String r1) {
            this.m = r1;
            return this;
        }

        public b r(long r1) {
            this.i = r1;
            return this;
        }

        public b s(d r1) {
            this.e = r1;
            return this;
        }

        public b t(com.yy.hiyo.wallet.base.revenue.gift.event.a r1) {
            this.d = r1;
            return this;
        }

        public GiftHandlerParam u() {
            w(this);
            return new GiftHandlerParam(this, null);
        }

        public b v(int r1) {
            this.j = r1;
            return this;
        }

        public b x(int r1) {
            this.q = r1;
            return this;
        }

        public b y(String r1) {
            this.h = r1;
            return this;
        }

        public b z(GiftFlashLocation r1) {
            this.k = r1;
            return this;
        }
    }

    static {
    }

    private GiftHandlerParam(b r3) {
        this.mGameId = "";
        this.cvid = "";
        this.mCurrencyType = 1805;
        this.scene = b.a(r3);
        this.mLifecycle = b.b(r3);
        this.mGiftListener = b.j(r3);
        this.mBehavior = b.k(r3);
        this.mShowInterceptor = b.l(r3);
        this.mRoomId = b.m(r3);
        this.cvid = b.n(r3);
        this.mAnchorUid = b.o(r3);
        this.mFlashLocation = b.p(r3);
        this.mRoomTag = b.q(r3);
        this.mChannelId = b.c(r3);
        this.mTopId = b.d(r3);
        this.mSubId = b.e(r3);
        this.mRecommendToken = b.f(r3);
        this.mBigEffectGiftListener = b.g(r3);
        this.mExpand = b.h(r3);
        if (b.i(r3) <= 0) goto L6;
        this.mCurrencyType = b.i(r3);
        return;
    }

    /* synthetic */ GiftHandlerParam(b r1, a r2) {
        this(r1);
    }

    public static b newBuilder(int r2) {
        return new b(r2, null);
    }

    @NonNull
    public long getAnchorUid() {
        return this.mAnchorUid;
    }

    @NonNull
    public d getBehavior() {
        return this.mBehavior;
    }

    public com.yy.hiyo.wallet.base.revenue.gift.event.a getBigEffectGiftListener() {
        return this.mBigEffectGiftListener;
    }

    public int getChannelId() {
        return this.mChannelId;
    }

    public int getCurrencyType() {
        return this.mCurrencyType;
    }

    public String getCvid() {
        return this.cvid;
    }

    public com.yy.hiyo.wallet.base.revenue.prop.bean.b getExpand() {
        return this.mExpand;
    }

    public GiftFlashLocation getFlashLocation() {
        return this.mFlashLocation;
    }

    public String getGameId() {
        return this.mGameId;
    }

    @Nullable
    public g getGiftListener() {
        return this.mGiftListener;
    }

    @Nullable
    public f getLifecycle() {
        return this.mLifecycle;
    }

    public String getRecommendToken() {
        return this.mRecommendToken;
    }

    @NonNull
    public String getRoomId() {
        return this.mRoomId;
    }

    public com.yy.hiyo.wallet.base.action.c getRoomTag() {
        return this.mRoomTag;
    }

    @Nullable
    public IShowGiftInterceptor getShowInterceptor() {
        return this.mShowInterceptor;
    }

    public String getSubId() {
        return this.mSubId;
    }

    public String getTopId() {
        return this.mTopId;
    }

    public void setChannelId(int r2) {
        setValue("mChannelId", Integer.valueOf(r2));
    }

    public void setCurrencyType(int r1) {
        this.mCurrencyType = r1;
    }

    public void setExpand(com.yy.hiyo.wallet.base.revenue.prop.bean.b r1) {
        this.mExpand = r1;
    }

    public void setGameId(String r1) {
        this.mGameId = r1;
    }

    public void setRoomTag(com.yy.hiyo.wallet.base.action.c r1) {
        this.mRoomTag = r1;
    }

    public String toString() {
        return "GiftHandlerParam{, mRoomId='" + this.mRoomId + "', mAnchorUid=" + this.mAnchorUid + ", mChannelId=" + this.mChannelId + ", mGameId='" + this.mGameId + "', mFlashLocation=" + this.mFlashLocation + ", mRoomTag=" + this.mRoomTag + ", mTopId='" + this.mTopId + "', mSubId='" + this.mSubId + "', expand='" + this.mExpand + "'}";
    }
}
