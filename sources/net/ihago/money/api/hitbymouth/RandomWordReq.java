package net.ihago.money.api.hitbymouth;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RandomWordReq extends AndroidMessage<RandomWordReq, Builder> {
    public static final ProtoAdapter<RandomWordReq> ADAPTER = null;
    public static final Parcelable.Creator<RandomWordReq> CREATOR = null;
    public static final String DEFAULT_GROUP_KEY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String group_key;

    public static final class Builder extends Message.Builder<RandomWordReq, Builder> {
        public String group_key;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RandomWordReq build() {
            return new RandomWordReq(this.group_key, super.buildUnknownFields());
        }

        public Builder group_key(String r1) {
            this.group_key = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RandomWordReq> r0 = ProtoAdapter.newMessageAdapter(RandomWordReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RandomWordReq(String r2) {
        this(r2, ByteString.EMPTY);
    }

    public RandomWordReq(String r2, ByteString r3) {
        super(ADAPTER, r3);
        this.group_key = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RandomWordReq) == true) goto L8;
        return false;
    L8:
        RandomWordReq r6 = (RandomWordReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.group_key, r6.group_key) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.group_key;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.group_key = this.group_key;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
