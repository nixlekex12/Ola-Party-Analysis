package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BulletScreenBroadCast extends AndroidMessage<BulletScreenBroadCast, Builder> {
    public static final ProtoAdapter<BulletScreenBroadCast> ADAPTER = null;
    public static final Parcelable.Creator<BulletScreenBroadCast> CREATOR = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Integer DEFAULT_STYLE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.roommsg.ScreenStyleNormal#ADAPTER", tag = 11)
    public final ScreenStyleNormal normal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer style;

    public static final class Builder extends Message.Builder<BulletScreenBroadCast, Builder> {
        public ScreenStyleNormal normal;
        public String source;
        public int style;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BulletScreenBroadCast build() {
            return new BulletScreenBroadCast(this.source, Integer.valueOf(this.style), this.normal, super.buildUnknownFields());
        }

        public Builder normal(ScreenStyleNormal r1) {
            this.normal = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder style(Integer r1) {
            this.style = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BulletScreenBroadCast> r0 = ProtoAdapter.newMessageAdapter(BulletScreenBroadCast.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STYLE = 0;
    }

    public BulletScreenBroadCast(String r2, Integer r3, ScreenStyleNormal r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BulletScreenBroadCast(String r2, Integer r3, ScreenStyleNormal r4, ByteString r5) {
        super(ADAPTER, r5);
        this.source = r2;
        this.style = r3;
        this.normal = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BulletScreenBroadCast) == true) goto L8;
        return false;
    L8:
        BulletScreenBroadCast r6 = (BulletScreenBroadCast) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L17;
        if (Internal.equals(this.style, r6.style) == false) goto L17;
        if (Internal.equals(this.normal, r6.normal) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.style;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ScreenStyleNormal r9 = this.normal;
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
        r0.source = this.source;
        r0.style = this.style.intValue();
        r0.normal = this.normal;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
