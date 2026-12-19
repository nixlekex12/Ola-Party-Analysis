package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class WemeetTab extends AndroidMessage<WemeetTab, Builder> {
    public static final ProtoAdapter<WemeetTab> ADAPTER = null;
    public static final Parcelable.Creator<WemeetTab> CREATOR = null;
    public static final Long DEFAULT_MISC = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long misc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    public static final class Builder extends Message.Builder<WemeetTab, Builder> {
        public long misc;
        public String title;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public WemeetTab build() {
            return new WemeetTab(this.title, Long.valueOf(this.misc), super.buildUnknownFields());
        }

        public Builder misc(Long r3) {
            this.misc = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<WemeetTab> r0 = ProtoAdapter.newMessageAdapter(WemeetTab.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MISC = 0L;
    }

    public WemeetTab(String r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public WemeetTab(String r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.title = r2;
        this.misc = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof WemeetTab) == true) goto L8;
        return false;
    L8:
        WemeetTab r6 = (WemeetTab) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L15;
        if (Internal.equals(this.misc, r6.misc) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.misc;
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
        r0.title = this.title;
        r0.misc = this.misc.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
