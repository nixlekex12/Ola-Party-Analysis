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
public final class CanDIYPushRes extends AndroidMessage<CanDIYPushRes, Builder> {
    public static final ProtoAdapter<CanDIYPushRes> ADAPTER = null;
    public static final Parcelable.Creator<CanDIYPushRes> CREATOR = null;
    public static final Integer DEFAULT_INTERVAL_TIME = null;
    public static final Integer DEFAULT_MAX_COUNT = null;
    public static final String DEFAULT_OUTTER_LIMIT_TXT = "";
    public static final Integer DEFAULT_REMAIN_COUNT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer interval_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer max_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String outter_limit_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer remain_count;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<CanDIYPushRes, Builder> {
        public int interval_time;
        public int max_count;
        public String outter_limit_txt;
        public int remain_count;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CanDIYPushRes build() {
            return new CanDIYPushRes(this.result, Integer.valueOf(this.remain_count), Integer.valueOf(this.max_count), Integer.valueOf(this.interval_time), this.outter_limit_txt, super.buildUnknownFields());
        }

        public Builder interval_time(Integer r1) {
            this.interval_time = r1.intValue();
            return this;
        }

        public Builder max_count(Integer r1) {
            this.max_count = r1.intValue();
            return this;
        }

        public Builder outter_limit_txt(String r1) {
            this.outter_limit_txt = r1;
            return this;
        }

        public Builder remain_count(Integer r1) {
            this.remain_count = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CanDIYPushRes> r0 = ProtoAdapter.newMessageAdapter(CanDIYPushRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REMAIN_COUNT = 0;
        DEFAULT_MAX_COUNT = 0;
        DEFAULT_INTERVAL_TIME = 0;
    }

    public CanDIYPushRes(Result r8, Integer r9, Integer r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CanDIYPushRes(Result r2, Integer r3, Integer r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.remain_count = r3;
        this.max_count = r4;
        this.interval_time = r5;
        this.outter_limit_txt = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CanDIYPushRes) == true) goto L8;
        return false;
    L8:
        CanDIYPushRes r6 = (CanDIYPushRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.remain_count, r6.remain_count) == false) goto L21;
        if (Internal.equals(this.max_count, r6.max_count) == false) goto L21;
        if (Internal.equals(this.interval_time, r6.interval_time) == false) goto L21;
        if (Internal.equals(this.outter_limit_txt, r6.outter_limit_txt) == false) goto L21;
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
        Integer r6 = this.remain_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.interval_time;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.outter_limit_txt;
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
        r0.remain_count = this.remain_count.intValue();
        r0.max_count = this.max_count.intValue();
        r0.interval_time = this.interval_time.intValue();
        r0.outter_limit_txt = this.outter_limit_txt;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
