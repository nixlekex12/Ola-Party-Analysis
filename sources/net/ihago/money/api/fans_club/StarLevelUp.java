package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class StarLevelUp extends AndroidMessage<StarLevelUp, Builder> {
    public static final ProtoAdapter<StarLevelUp> ADAPTER = null;
    public static final Parcelable.Creator<StarLevelUp> CREATOR = null;
    public static final Boolean DEFAULT_AGAIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean again;

    @WireField(adapter = "net.ihago.money.api.fans_club.Badge#ADAPTER", tag = 1)
    public final Badge badge;

    public static final class Builder extends Message.Builder<StarLevelUp, Builder> {
        public boolean again;
        public Badge badge;

        public Builder() {
        }

        public Builder again(Boolean r1) {
            this.again = r1.booleanValue();
            return this;
        }

        public Builder badge(Badge r1) {
            this.badge = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public StarLevelUp build() {
            return new StarLevelUp(this.badge, Boolean.valueOf(this.again), super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<StarLevelUp> r0 = ProtoAdapter.newMessageAdapter(StarLevelUp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AGAIN = Boolean.FALSE;
    }

    public StarLevelUp(Badge r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public StarLevelUp(Badge r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.badge = r2;
        this.again = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof StarLevelUp) == true) goto L8;
        return false;
    L8:
        StarLevelUp r6 = (StarLevelUp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.badge, r6.badge) == false) goto L15;
        if (Internal.equals(this.again, r6.again) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Badge r2 = this.badge;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.again;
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
        r0.badge = this.badge;
        r0.again = this.again.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
