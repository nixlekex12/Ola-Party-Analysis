package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ItemTag extends AndroidMessage<ItemTag, Builder> {
    public static final ProtoAdapter<ItemTag> ADAPTER = null;
    public static final Parcelable.Creator<ItemTag> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_TAGNAME = "";
    public static final String DEFAULT_TAGURL = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String ID;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tagName;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String tagUrl;

    public static final class Builder extends Message.Builder<ItemTag, Builder> {
        public String ID;
        public String tagName;
        public String tagUrl;

        public Builder() {
        }

        public Builder ID(String r1) {
            this.ID = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ItemTag build() {
            return new ItemTag(this.ID, this.tagName, this.tagUrl, super.buildUnknownFields());
        }

        public Builder tagName(String r1) {
            this.tagName = r1;
            return this;
        }

        public Builder tagUrl(String r1) {
            this.tagUrl = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ItemTag> r0 = ProtoAdapter.newMessageAdapter(ItemTag.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ItemTag(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ItemTag(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.ID = r2;
        this.tagName = r3;
        this.tagUrl = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ItemTag) == true) goto L8;
        return false;
    L8:
        ItemTag r6 = (ItemTag) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.ID, r6.ID) == false) goto L17;
        if (Internal.equals(this.tagName, r6.tagName) == false) goto L17;
        if (Internal.equals(this.tagUrl, r6.tagUrl) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.ID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.tagName;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.tagUrl;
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
        r0.ID = this.ID;
        r0.tagName = this.tagName;
        r0.tagUrl = this.tagUrl;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
