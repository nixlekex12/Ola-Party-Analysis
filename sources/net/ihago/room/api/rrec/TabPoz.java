package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TabPoz extends AndroidMessage<TabPoz, Builder> {
    public static final ProtoAdapter<TabPoz> ADAPTER = null;
    public static final Parcelable.Creator<TabPoz> CREATOR = null;
    public static final Integer DEFAULT_POZ = null;
    public static final Integer DEFAULT_TAB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 2)
    public final Integer poz;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
    public final Integer tab;

    public static final class Builder extends Message.Builder<TabPoz, Builder> {
        public int poz;
        public int tab;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TabPoz build() {
            return new TabPoz(Integer.valueOf(this.tab), Integer.valueOf(this.poz), super.buildUnknownFields());
        }

        public Builder poz(Integer r1) {
            this.poz = r1.intValue();
            return this;
        }

        public Builder tab(Integer r1) {
            this.tab = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TabPoz> r0 = ProtoAdapter.newMessageAdapter(TabPoz.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB = 0;
        DEFAULT_POZ = 0;
    }

    public TabPoz(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public TabPoz(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.tab = r2;
        this.poz = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TabPoz) == true) goto L8;
        return false;
    L8:
        TabPoz r6 = (TabPoz) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.tab, r6.tab) == false) goto L15;
        if (Internal.equals(this.poz, r6.poz) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.tab;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.poz;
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
        r0.tab = this.tab.intValue();
        r0.poz = this.poz.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
