package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PullBifollowListReq extends AndroidMessage<PullBifollowListReq, Builder> {
    public static final ProtoAdapter<PullBifollowListReq> ADAPTER = null;
    public static final Parcelable.Creator<PullBifollowListReq> CREATOR = null;
    public static final Long DEFAULT_CUR_PAGE = null;
    public static final Boolean DEFAULT_IGNORE_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long cur_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean ignore_status;

    public static final class Builder extends Message.Builder<PullBifollowListReq, Builder> {
        public long cur_page;
        public boolean ignore_status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PullBifollowListReq build() {
            return new PullBifollowListReq(Boolean.valueOf(this.ignore_status), Long.valueOf(this.cur_page), super.buildUnknownFields());
        }

        public Builder cur_page(Long r3) {
            this.cur_page = r3.longValue();
            return this;
        }

        public Builder ignore_status(Boolean r1) {
            this.ignore_status = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PullBifollowListReq> r0 = ProtoAdapter.newMessageAdapter(PullBifollowListReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IGNORE_STATUS = Boolean.FALSE;
        DEFAULT_CUR_PAGE = 0L;
    }

    public PullBifollowListReq(Boolean r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public PullBifollowListReq(Boolean r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.ignore_status = r2;
        this.cur_page = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PullBifollowListReq) == true) goto L8;
        return false;
    L8:
        PullBifollowListReq r6 = (PullBifollowListReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.ignore_status, r6.ignore_status) == false) goto L15;
        if (Internal.equals(this.cur_page, r6.cur_page) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.ignore_status;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.cur_page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ignore_status = this.ignore_status.booleanValue();
        r0.cur_page = this.cur_page.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
