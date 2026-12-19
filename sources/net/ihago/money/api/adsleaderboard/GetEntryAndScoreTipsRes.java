package net.ihago.money.api.adsleaderboard;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntryAndScoreTipsRes extends AndroidMessage<GetEntryAndScoreTipsRes, Builder> {
    public static final ProtoAdapter<GetEntryAndScoreTipsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntryAndScoreTipsRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_SCORE_TIPS = null;
    public static final Long DEFAULT_LAST_WEEK_SCORE = null;
    public static final String DEFAULT_URL = "";
    public static final Boolean DEFAULT_VISIBLE_ENTRY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has_score_tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long last_week_score;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean visible_entry;

    public static final class Builder extends Message.Builder<GetEntryAndScoreTipsRes, Builder> {
        public boolean has_score_tips;
        public long last_week_score;
        public Result result;
        public String url;
        public boolean visible_entry;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntryAndScoreTipsRes build() {
            return new GetEntryAndScoreTipsRes(this.result, Boolean.valueOf(this.visible_entry), this.url, Boolean.valueOf(this.has_score_tips), Long.valueOf(this.last_week_score), super.buildUnknownFields());
        }

        public Builder has_score_tips(Boolean r1) {
            this.has_score_tips = r1.booleanValue();
            return this;
        }

        public Builder last_week_score(Long r3) {
            this.last_week_score = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder visible_entry(Boolean r1) {
            this.visible_entry = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntryAndScoreTipsRes> r0 = ProtoAdapter.newMessageAdapter(GetEntryAndScoreTipsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_VISIBLE_ENTRY = r1;
        DEFAULT_HAS_SCORE_TIPS = r1;
        DEFAULT_LAST_WEEK_SCORE = 0L;
    }

    public GetEntryAndScoreTipsRes(Result r8, Boolean r9, String r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetEntryAndScoreTipsRes(Result r2, Boolean r3, String r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.visible_entry = r3;
        this.url = r4;
        this.has_score_tips = r5;
        this.last_week_score = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntryAndScoreTipsRes) == true) goto L8;
        return false;
    L8:
        GetEntryAndScoreTipsRes r6 = (GetEntryAndScoreTipsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.visible_entry, r6.visible_entry) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (Internal.equals(this.has_score_tips, r6.has_score_tips) == false) goto L21;
        if (Internal.equals(this.last_week_score, r6.last_week_score) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.visible_entry;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.has_score_tips;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.last_week_score;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.visible_entry = this.visible_entry.booleanValue();
        r0.url = this.url;
        r0.has_score_tips = this.has_score_tips.booleanValue();
        r0.last_week_score = this.last_week_score.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
