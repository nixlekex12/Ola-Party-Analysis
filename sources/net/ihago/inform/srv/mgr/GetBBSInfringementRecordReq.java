package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBBSInfringementRecordReq extends AndroidMessage<GetBBSInfringementRecordReq, Builder> {
    public static final ProtoAdapter<GetBBSInfringementRecordReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBBSInfringementRecordReq> CREATOR = null;
    public static final Long DEFAULT_CUR_PAGE = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Boolean DEFAULT_EXPORT = null;
    public static final Long DEFAULT_PAGE_SIZE = null;
    public static final Long DEFAULT_START_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cur_page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean export;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long page_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long start_time;

    public static final class Builder extends Message.Builder<GetBBSInfringementRecordReq, Builder> {
        public long cur_page;
        public long end_time;
        public boolean export;
        public long page_size;
        public long start_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBBSInfringementRecordReq build() {
            return new GetBBSInfringementRecordReq(Long.valueOf(this.start_time), Long.valueOf(this.end_time), Long.valueOf(this.cur_page), Long.valueOf(this.page_size), Boolean.valueOf(this.export), super.buildUnknownFields());
        }

        public Builder cur_page(Long r3) {
            this.cur_page = r3.longValue();
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder export(Boolean r1) {
            this.export = r1.booleanValue();
            return this;
        }

        public Builder page_size(Long r3) {
            this.page_size = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetBBSInfringementRecordReq> r0 = ProtoAdapter.newMessageAdapter(GetBBSInfringementRecordReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_CUR_PAGE = 0L;
        DEFAULT_PAGE_SIZE = 0L;
        DEFAULT_EXPORT = Boolean.FALSE;
    }

    public GetBBSInfringementRecordReq(Long r8, Long r9, Long r10, Long r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetBBSInfringementRecordReq(Long r2, Long r3, Long r4, Long r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.start_time = r2;
        this.end_time = r3;
        this.cur_page = r4;
        this.page_size = r5;
        this.export = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBBSInfringementRecordReq) == true) goto L8;
        return false;
    L8:
        GetBBSInfringementRecordReq r6 = (GetBBSInfringementRecordReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L21;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L21;
        if (Internal.equals(this.cur_page, r6.cur_page) == false) goto L21;
        if (Internal.equals(this.page_size, r6.page_size) == false) goto L21;
        if (Internal.equals(this.export, r6.export) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.start_time;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.end_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.cur_page;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.page_size;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.export;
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
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.cur_page = this.cur_page.longValue();
        r0.page_size = this.page_size.longValue();
        r0.export = this.export.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
