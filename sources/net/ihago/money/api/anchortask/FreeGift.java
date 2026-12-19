package net.ihago.money.api.anchortask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FreeGift extends AndroidMessage<FreeGift, Builder> {
    public static final ProtoAdapter<FreeGift> ADAPTER = null;
    public static final Parcelable.Creator<FreeGift> CREATOR = null;
    public static final Long DEFAULT_COMPLETED_NUM = null;
    public static final String DEFAULT_MSG = "";
    public static final Long DEFAULT_NUM = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final GiftTaskStatus DEFAULT_STATUS = null;
    public static final Long DEFAULT_TASK_ID = null;
    public static final Long DEFAULT_WANT_COMPLETE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long completed_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String pic_url;

    @WireField(adapter = "net.ihago.money.api.anchortask.GiftTaskStatus#ADAPTER", tag = 4)
    public final GiftTaskStatus status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long task_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long want_complete;

    public static final class Builder extends Message.Builder<FreeGift, Builder> {
        private int _status_value;
        public long completed_num;
        public String msg;
        public long num;
        public String pic_url;
        public GiftTaskStatus status;
        public long task_id;
        public long want_complete;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FreeGift build() {
            return new FreeGift(Long.valueOf(this.task_id), Long.valueOf(this.num), this.msg, this.status, this._status_value, Long.valueOf(this.want_complete), Long.valueOf(this.completed_num), this.pic_url, super.buildUnknownFields());
        }

        public Builder completed_num(Long r3) {
            this.completed_num = r3.longValue();
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder num(Long r3) {
            this.num = r3.longValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder status(GiftTaskStatus r2) {
            this.status = r2;
            if (r2 == GiftTaskStatus.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder task_id(Long r3) {
            this.task_id = r3.longValue();
            return this;
        }

        public Builder want_complete(Long r3) {
            this.want_complete = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FreeGift> r0 = ProtoAdapter.newMessageAdapter(FreeGift.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TASK_ID = 0L;
        DEFAULT_NUM = 0L;
        DEFAULT_STATUS = GiftTaskStatus.kStatusUnfinished;
        DEFAULT_WANT_COMPLETE = 0L;
        DEFAULT_COMPLETED_NUM = 0L;
    }

    public FreeGift(Long r11, Long r12, String r13, GiftTaskStatus r14, int r15, Long r16, Long r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public FreeGift(Long r2, Long r3, String r4, GiftTaskStatus r5, int r6, Long r7, Long r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_STATUS.getValue();
        this.task_id = r2;
        this.num = r3;
        this.msg = r4;
        this.status = r5;
        this._status_value = r6;
        this.want_complete = r7;
        this.completed_num = r8;
        this.pic_url = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FreeGift) == true) goto L8;
        return false;
    L8:
        FreeGift r6 = (FreeGift) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.task_id, r6.task_id) == false) goto L27;
        if (Internal.equals(this.num, r6.num) == false) goto L27;
        if (Internal.equals(this.msg, r6.msg) == false) goto L27;
        if (Internal.equals(this.status, r6.status) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L27;
        if (Internal.equals(this.want_complete, r6.want_complete) == false) goto L27;
        if (Internal.equals(this.completed_num, r6.completed_num) == false) goto L27;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L27;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.task_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiftTaskStatus r12 = this.status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._status_value) * 37;
        Long r15 = this.want_complete;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.completed_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.pic_url;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.task_id = this.task_id.longValue();
        r0.num = this.num.longValue();
        r0.msg = this.msg;
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.want_complete = this.want_complete.longValue();
        r0.completed_num = this.completed_num.longValue();
        r0.pic_url = this.pic_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
