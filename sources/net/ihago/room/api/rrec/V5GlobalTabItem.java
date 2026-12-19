package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class V5GlobalTabItem extends AndroidMessage<V5GlobalTabItem, Builder> {
    public static final ProtoAdapter<V5GlobalTabItem> ADAPTER = null;
    public static final Parcelable.Creator<V5GlobalTabItem> CREATOR = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String msg;

    public static final class Builder extends Message.Builder<V5GlobalTabItem, Builder> {
        public String country;
        public String icon;
        public String msg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public V5GlobalTabItem build() {
            return new V5GlobalTabItem(this.country, this.icon, this.msg, super.buildUnknownFields());
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<V5GlobalTabItem> r0 = ProtoAdapter.newMessageAdapter(V5GlobalTabItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public V5GlobalTabItem(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public V5GlobalTabItem(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.country = r2;
        this.icon = r3;
        this.msg = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof V5GlobalTabItem) == true) goto L8;
        return false;
    L8:
        V5GlobalTabItem r6 = (V5GlobalTabItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.country, r6.country) == false) goto L17;
        if (Internal.equals(this.icon, r6.icon) == false) goto L17;
        if (Internal.equals(this.msg, r6.msg) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.country;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.msg;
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
        r0.country = this.country;
        r0.icon = this.icon;
        r0.msg = this.msg;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
