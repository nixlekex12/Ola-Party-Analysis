package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUnreadNoticeCountsRes extends AndroidMessage<GetUnreadNoticeCountsRes, Builder> {
    public static final ProtoAdapter<GetUnreadNoticeCountsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUnreadNoticeCountsRes> CREATOR = null;
    public static final Integer DEFAULT_TOTAL_UNREAD_COUNTS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.NoticeItem#ADAPTER", tag = 3)
    public final NoticeItem latest_notice;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer total_unread_counts;

    public static final class Builder extends Message.Builder<GetUnreadNoticeCountsRes, Builder> {
        public NoticeItem latest_notice;
        public Result result;
        public int total_unread_counts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUnreadNoticeCountsRes build() {
            return new GetUnreadNoticeCountsRes(this.result, Integer.valueOf(this.total_unread_counts), this.latest_notice, super.buildUnknownFields());
        }

        public Builder latest_notice(NoticeItem r1) {
            this.latest_notice = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder total_unread_counts(Integer r1) {
            this.total_unread_counts = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUnreadNoticeCountsRes> r0 = ProtoAdapter.newMessageAdapter(GetUnreadNoticeCountsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TOTAL_UNREAD_COUNTS = 0;
    }

    public GetUnreadNoticeCountsRes(Result r2, Integer r3, NoticeItem r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetUnreadNoticeCountsRes(Result r2, Integer r3, NoticeItem r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.total_unread_counts = r3;
        this.latest_notice = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUnreadNoticeCountsRes) == true) goto L8;
        return false;
    L8:
        GetUnreadNoticeCountsRes r6 = (GetUnreadNoticeCountsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.total_unread_counts, r6.total_unread_counts) == false) goto L17;
        if (Internal.equals(this.latest_notice, r6.latest_notice) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.total_unread_counts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        NoticeItem r9 = this.latest_notice;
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
        r0.result = this.result;
        r0.total_unread_counts = this.total_unread_counts.intValue();
        r0.latest_notice = this.latest_notice;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
