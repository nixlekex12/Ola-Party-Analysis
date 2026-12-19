package net.ihago.money.api.adsleaderboard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final String DEFAULT_CRANK_KEY = "";
    public static final String DEFAULT_CRANK_NAME = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_SHOW_USER_NUM = null;
    public static final Long DEFAULT_START_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.adsleaderboard.GetConfigRes$AdTypeScore#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<AdTypeScore> ad_type_scores;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String crank_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String crank_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long end_time;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long show_user_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long start_time;

    public static final class AdTypeScore extends AndroidMessage<AdTypeScore, Builder> {
        public static final ProtoAdapter<AdTypeScore> ADAPTER = null;
        public static final Parcelable.Creator<AdTypeScore> CREATOR = null;
        public static final String DEFAULT_AD_TYPE = "";
        public static final Long DEFAULT_LIMIT = null;
        public static final Long DEFAULT_SCORE = null;
        private static final long serialVersionUID = 0;
        private boolean __isDefaultInstance;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
        public final String ad_type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
        public final Long limit;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
        public final Long score;

        public static final class Builder extends Message.Builder<AdTypeScore, Builder> {
            public String ad_type;
            public long limit;
            public long score;

            public Builder() {
            }

            public Builder ad_type(String r1) {
                this.ad_type = r1;
                return this;
            }

            @Override // com.squareup.wire.Message.Builder
            public /* bridge */ /* synthetic */ Message build() {
                return build();
            }

            @Override // com.squareup.wire.Message.Builder
            public AdTypeScore build() {
                return new AdTypeScore(this.ad_type, Long.valueOf(this.score), Long.valueOf(this.limit), super.buildUnknownFields());
            }

            public Builder limit(Long r3) {
                this.limit = r3.longValue();
                return this;
            }

            public Builder score(Long r3) {
                this.score = r3.longValue();
                return this;
            }
        }

        static {
            ProtoAdapter<AdTypeScore> r0 = ProtoAdapter.newMessageAdapter(AdTypeScore.class);
            ADAPTER = r0;
            CREATOR = AndroidMessage.newCreator(r0);
            DEFAULT_SCORE = 0L;
            DEFAULT_LIMIT = 0L;
        }

        public AdTypeScore(String r2, Long r3, Long r4) {
            this(r2, r3, r4, ByteString.EMPTY);
        }

        public AdTypeScore(String r2, Long r3, Long r4, ByteString r5) {
            super(ADAPTER, r5);
            this.ad_type = r2;
            this.score = r3;
            this.limit = r4;
        }

        public final boolean __isDefaultInstance() {
            return this.__isDefaultInstance;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof AdTypeScore) == true) goto L8;
            return false;
        L8:
            AdTypeScore r6 = (AdTypeScore) r5;
            if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
        L17:
            return false;
        L11:
            if (Internal.equals(this.ad_type, r6.ad_type) == false) goto L17;
            if (Internal.equals(this.score, r6.score) == false) goto L17;
            if (Internal.equals(this.limit, r6.limit) == false) goto L17;
            return true;
        }

        public int hashCode() {
            int r0 = this.hashCode;
            if (r0 != 0) goto L17;
            int r1 = unknownFields().hashCode() * 37;
            String r2 = this.ad_type;
            int r3 = 0;
            if (r2 == null) goto L7;
            int r4 = r2.hashCode();
        L8:
            int r5 = (r1 + r4) * 37;
            Long r6 = this.score;
            if (r6 == null) goto L11;
            int r7 = r6.hashCode();
        L12:
            int r8 = (r5 + r7) * 37;
            Long r9 = this.limit;
            if (r9 == null) goto L15;
            r3 = r9.hashCode();
        L15:
            int r10 = r8 + r3;
            this.hashCode = r10;
            return r10;
        L11:
            r7 = 0;
            goto L12
        L7:
            r4 = 0;
            goto L8
        L17:
            return r0;
        }

        @Override // com.squareup.wire.Message
        public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
            return newBuilder();
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder r0 = new Builder();
            r0.ad_type = this.ad_type;
            r0.score = this.score.longValue();
            r0.limit = this.limit.longValue();
            r0.addUnknownFields(unknownFields());
            return r0;
        }
    }

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<AdTypeScore> ad_type_scores;
        public String crank_key;
        public String crank_name;
        public long end_time;
        public Result result;
        public long show_user_num;
        public long start_time;

        public Builder() {
            this.ad_type_scores = Internal.newMutableList();
        }

        public Builder ad_type_scores(List<AdTypeScore> r1) {
            Internal.checkElementsNotNull(r1);
            this.ad_type_scores = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, this.crank_name, this.crank_key, Long.valueOf(this.start_time), Long.valueOf(this.end_time), Long.valueOf(this.show_user_num), this.ad_type_scores, super.buildUnknownFields());
        }

        public Builder crank_key(String r1) {
            this.crank_key = r1;
            return this;
        }

        public Builder crank_name(String r1) {
            this.crank_name = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_user_num(Long r3) {
            this.show_user_num = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_SHOW_USER_NUM = 0L;
    }

    public GetConfigRes(Result r10, String r11, String r12, Long r13, Long r14, Long r15, List<AdTypeScore> r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, String r3, String r4, Long r5, Long r6, Long r7, List<AdTypeScore> r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.crank_name = r3;
        this.crank_key = r4;
        this.start_time = r5;
        this.end_time = r6;
        this.show_user_num = r7;
        this.ad_type_scores = Internal.immutableCopyOf("ad_type_scores", r8);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.crank_name, r6.crank_name) == false) goto L25;
        if (Internal.equals(this.crank_key, r6.crank_key) == false) goto L25;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L25;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L25;
        if (Internal.equals(this.show_user_num, r6.show_user_num) == false) goto L25;
        if (this.ad_type_scores.equals(r6.ad_type_scores) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.crank_name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.crank_key;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.start_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.end_time;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.show_user_num;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = ((r17 + r3) * 37) + this.ad_type_scores.hashCode();
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.crank_name = this.crank_name;
        r0.crank_key = this.crank_key;
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.show_user_num = this.show_user_num.longValue();
        r0.ad_type_scores = Internal.copyOf(this.ad_type_scores);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
