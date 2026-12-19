package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetSummaryRes extends AndroidMessage<GetSummaryRes, Builder> {
    public static final ProtoAdapter<GetSummaryRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSummaryRes> CREATOR = null;
    public static final Long DEFAULT_GET_COMMENTS = null;
    public static final Long DEFAULT_GET_LIKES = null;
    public static final Long DEFAULT_GET_REPLYS = null;
    public static final Long DEFAULT_GET_VIEWS = null;
    public static final Long DEFAULT_TOP_COMMENTS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long get_comments;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long get_likes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long get_replys;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long get_views;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long top_comments;

    public static final class Builder extends Message.Builder<GetSummaryRes, Builder> {
        public long get_comments;
        public long get_likes;
        public long get_replys;
        public long get_views;
        public Result result;
        public long top_comments;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSummaryRes build() {
            return new GetSummaryRes(this.result, Long.valueOf(this.get_likes), Long.valueOf(this.get_comments), Long.valueOf(this.get_replys), Long.valueOf(this.get_views), Long.valueOf(this.top_comments), super.buildUnknownFields());
        }

        public Builder get_comments(Long r3) {
            this.get_comments = r3.longValue();
            return this;
        }

        public Builder get_likes(Long r3) {
            this.get_likes = r3.longValue();
            return this;
        }

        public Builder get_replys(Long r3) {
            this.get_replys = r3.longValue();
            return this;
        }

        public Builder get_views(Long r3) {
            this.get_views = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder top_comments(Long r3) {
            this.top_comments = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetSummaryRes> r0 = ProtoAdapter.newMessageAdapter(GetSummaryRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GET_LIKES = 0L;
        DEFAULT_GET_COMMENTS = 0L;
        DEFAULT_GET_REPLYS = 0L;
        DEFAULT_GET_VIEWS = 0L;
        DEFAULT_TOP_COMMENTS = 0L;
    }

    public GetSummaryRes(Result r9, Long r10, Long r11, Long r12, Long r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetSummaryRes(Result r2, Long r3, Long r4, Long r5, Long r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.get_likes = r3;
        this.get_comments = r4;
        this.get_replys = r5;
        this.get_views = r6;
        this.top_comments = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSummaryRes) == true) goto L8;
        return false;
    L8:
        GetSummaryRes r6 = (GetSummaryRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.get_likes, r6.get_likes) == false) goto L23;
        if (Internal.equals(this.get_comments, r6.get_comments) == false) goto L23;
        if (Internal.equals(this.get_replys, r6.get_replys) == false) goto L23;
        if (Internal.equals(this.get_views, r6.get_views) == false) goto L23;
        if (Internal.equals(this.top_comments, r6.top_comments) == false) goto L23;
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
        Long r6 = this.get_likes;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.get_comments;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.get_replys;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.get_views;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.top_comments;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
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
        r0.get_likes = this.get_likes.longValue();
        r0.get_comments = this.get_comments.longValue();
        r0.get_replys = this.get_replys.longValue();
        r0.get_views = this.get_views.longValue();
        r0.top_comments = this.top_comments.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
