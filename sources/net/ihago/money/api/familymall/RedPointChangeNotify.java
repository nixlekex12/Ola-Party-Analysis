package net.ihago.money.api.familymall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RedPointChangeNotify extends AndroidMessage<RedPointChangeNotify, Builder> {
    public static final ProtoAdapter<RedPointChangeNotify> ADAPTER = null;
    public static final Parcelable.Creator<RedPointChangeNotify> CREATOR = null;
    public static final Boolean DEFAULT_RED_POINT = null;
    public static final String DEFAULT_RED_POINT_VER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean red_point;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String red_point_ver;

    public static final class Builder extends Message.Builder<RedPointChangeNotify, Builder> {
        public boolean red_point;
        public String red_point_ver;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RedPointChangeNotify build() {
            return new RedPointChangeNotify(Boolean.valueOf(this.red_point), this.red_point_ver, super.buildUnknownFields());
        }

        public Builder red_point(Boolean r1) {
            this.red_point = r1.booleanValue();
            return this;
        }

        public Builder red_point_ver(String r1) {
            this.red_point_ver = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RedPointChangeNotify> r0 = ProtoAdapter.newMessageAdapter(RedPointChangeNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RED_POINT = Boolean.FALSE;
    }

    public RedPointChangeNotify(Boolean r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RedPointChangeNotify(Boolean r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.red_point = r2;
        this.red_point_ver = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RedPointChangeNotify) == true) goto L8;
        return false;
    L8:
        RedPointChangeNotify r6 = (RedPointChangeNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.red_point, r6.red_point) == false) goto L15;
        if (Internal.equals(this.red_point_ver, r6.red_point_ver) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.red_point;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.red_point_ver;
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
        r0.red_point = this.red_point.booleanValue();
        r0.red_point_ver = this.red_point_ver;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
