package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlaceHolderModule extends AndroidMessage<PlaceHolderModule, Builder> {
    public static final ProtoAdapter<PlaceHolderModule> ADAPTER = null;
    public static final Parcelable.Creator<PlaceHolderModule> CREATOR = null;
    public static final String DEFAULT_ICON_URL = "";
    public static final Long DEFAULT_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_POS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer pos;

    public static final class Builder extends Message.Builder<PlaceHolderModule, Builder> {
        public String icon_url;
        public long id;
        public String name;
        public int pos;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PlaceHolderModule build() {
            return new PlaceHolderModule(this.name, Integer.valueOf(this.pos), this.icon_url, Long.valueOf(this.id), super.buildUnknownFields());
        }

        public Builder icon_url(String r1) {
            this.icon_url = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder pos(Integer r1) {
            this.pos = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PlaceHolderModule> r0 = ProtoAdapter.newMessageAdapter(PlaceHolderModule.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POS = 0;
        DEFAULT_ID = 0L;
    }

    public PlaceHolderModule(String r7, Integer r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public PlaceHolderModule(String r2, Integer r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.name = r2;
        this.pos = r3;
        this.icon_url = r4;
        this.id = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlaceHolderModule) == true) goto L8;
        return false;
    L8:
        PlaceHolderModule r6 = (PlaceHolderModule) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.name, r6.name) == false) goto L19;
        if (Internal.equals(this.pos, r6.pos) == false) goto L19;
        if (Internal.equals(this.icon_url, r6.icon_url) == false) goto L19;
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.pos;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.id;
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
        r0.name = this.name;
        r0.pos = this.pos.intValue();
        r0.icon_url = this.icon_url;
        r0.id = this.id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
