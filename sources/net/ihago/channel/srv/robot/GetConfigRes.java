package net.ihago.channel.srv.robot;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_ENTRANCE_GRAY = null;
    public static final Integer DEFAULT_MAX_ROBOTS = null;
    public static final Long DEFAULT_ROBOTUID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean entrance_gray;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer max_robots;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long robotUid;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public boolean entrance_gray;
        public int max_robots;
        public Result result;
        public long robotUid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Boolean.valueOf(this.entrance_gray), Integer.valueOf(this.max_robots), Long.valueOf(this.robotUid), super.buildUnknownFields());
        }

        public Builder entrance_gray(Boolean r1) {
            this.entrance_gray = r1.booleanValue();
            return this;
        }

        public Builder max_robots(Integer r1) {
            this.max_robots = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder robotUid(Long r3) {
            this.robotUid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTRANCE_GRAY = Boolean.FALSE;
        DEFAULT_MAX_ROBOTS = 0;
        DEFAULT_ROBOTUID = 0L;
    }

    public GetConfigRes(Result r7, Boolean r8, Integer r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Boolean r3, Integer r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.entrance_gray = r3;
        this.max_robots = r4;
        this.robotUid = r5;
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
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.entrance_gray, r6.entrance_gray) == false) goto L19;
        if (Internal.equals(this.max_robots, r6.max_robots) == false) goto L19;
        if (Internal.equals(this.robotUid, r6.robotUid) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.entrance_gray;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_robots;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.robotUid;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.entrance_gray = this.entrance_gray.booleanValue();
        r0.max_robots = this.max_robots.intValue();
        r0.robotUid = this.robotUid.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
