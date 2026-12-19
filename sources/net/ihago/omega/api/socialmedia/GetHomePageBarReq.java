package net.ihago.omega.api.socialmedia;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetHomePageBarReq extends AndroidMessage<GetHomePageBarReq, Builder> {
    public static final ProtoAdapter<GetHomePageBarReq> ADAPTER = null;
    public static final Parcelable.Creator<GetHomePageBarReq> CREATOR = null;
    public static final Integer DEFAULT_LAUNCH_APP_COUNT = null;
    public static final Integer DEFAULT_LAUNCH_APP_COUNT_PER_DAY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer launch_app_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer launch_app_count_per_day;

    public static final class Builder extends Message.Builder<GetHomePageBarReq, Builder> {
        public int launch_app_count;
        public int launch_app_count_per_day;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetHomePageBarReq build() {
            return new GetHomePageBarReq(Integer.valueOf(this.launch_app_count), Integer.valueOf(this.launch_app_count_per_day), super.buildUnknownFields());
        }

        public Builder launch_app_count(Integer r1) {
            this.launch_app_count = r1.intValue();
            return this;
        }

        public Builder launch_app_count_per_day(Integer r1) {
            this.launch_app_count_per_day = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetHomePageBarReq> r0 = ProtoAdapter.newMessageAdapter(GetHomePageBarReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LAUNCH_APP_COUNT = 0;
        DEFAULT_LAUNCH_APP_COUNT_PER_DAY = 0;
    }

    public GetHomePageBarReq(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetHomePageBarReq(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.launch_app_count = r2;
        this.launch_app_count_per_day = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetHomePageBarReq) == true) goto L8;
        return false;
    L8:
        GetHomePageBarReq r6 = (GetHomePageBarReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.launch_app_count, r6.launch_app_count) == false) goto L15;
        if (Internal.equals(this.launch_app_count_per_day, r6.launch_app_count_per_day) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.launch_app_count;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.launch_app_count_per_day;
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
        r0.launch_app_count = this.launch_app_count.intValue();
        r0.launch_app_count_per_day = this.launch_app_count_per_day.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
