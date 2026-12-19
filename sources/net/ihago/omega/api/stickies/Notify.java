package net.ihago.omega.api.stickies;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Notify extends AndroidMessage<Notify, Builder> {
    public static final ProtoAdapter<Notify> ADAPTER = null;
    public static final Parcelable.Creator<Notify> CREATOR = null;
    public static final URI DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "net.ihago.omega.api.stickies.ApplyStickyNotify#ADAPTER", tag = 10)
    public final ApplyStickyNotify apply_sticky;

    @WireField(adapter = "net.ihago.omega.api.stickies.ClearStickyNotify#ADAPTER", tag = 12)
    public final ClearStickyNotify clear_sticky;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.omega.api.stickies.RemoveStickyNotify#ADAPTER", tag = 11)
    public final RemoveStickyNotify remove_sticky;

    @WireField(adapter = "net.ihago.omega.api.stickies.Notify$URI#ADAPTER", tag = 2)
    public final URI uri;

    public static final class Builder extends Message.Builder<Notify, Builder> {
        private int _uri_value;
        public ApplyStickyNotify apply_sticky;
        public ClearStickyNotify clear_sticky;
        public Header header;
        public RemoveStickyNotify remove_sticky;
        public URI uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        public Builder apply_sticky(ApplyStickyNotify r1) {
            this.apply_sticky = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Notify build() {
            return new Notify(this.header, this.uri, this._uri_value, this.apply_sticky, this.remove_sticky, this.clear_sticky, super.buildUnknownFields());
        }

        public Builder clear_sticky(ClearStickyNotify r1) {
            this.clear_sticky = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder remove_sticky(RemoveStickyNotify r1) {
            this.remove_sticky = r1;
            return this;
        }

        public Builder uri(URI r2) {
            this.uri = r2;
            if (r2 == URI.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    public static final enum URI extends Enum<URI> implements WireEnum {
        private static final /* synthetic */ URI[] $VALUES = null;
        public static final ProtoAdapter<URI> ADAPTER = null;
        public static final URI APPLY_STICKY = null;
        public static final URI CLEAR_STICKY = null;
        public static final URI DO_NOT_USE = null;
        public static final URI REMOVE_STICKY = null;
        public static final URI UNRECOGNIZED = null;
        private final int value;

        static {
            URI r0 = new URI("DO_NOT_USE", 0, 0);
            DO_NOT_USE = r0;
            URI r1 = new URI("APPLY_STICKY", 1, 1);
            APPLY_STICKY = r1;
            URI r3 = new URI("REMOVE_STICKY", 2, 2);
            REMOVE_STICKY = r3;
            URI r5 = new URI("CLEAR_STICKY", 3, 3);
            CLEAR_STICKY = r5;
            URI r7 = new URI("UNRECOGNIZED", 4, -1);
            UNRECOGNIZED = r7;
            $VALUES = new URI[]{r0, r1, r3, r5, r7};
            ADAPTER = ProtoAdapter.newEnumAdapter(URI.class);
        }

        private URI(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static URI fromValue(int r1) {
            if (r1 == 0) goto L18;
            if (r1 == 1) goto L16;
            if (r1 == 2) goto L14;
            if (r1 == 3) goto L12;
            return UNRECOGNIZED;
        L12:
            return CLEAR_STICKY;
        L14:
            return REMOVE_STICKY;
        L16:
            return APPLY_STICKY;
        L18:
            return DO_NOT_USE;
        }

        public static URI valueOf(String r1) {
            return (URI) Enum.valueOf(URI.class, r1);
        }

        public static URI[] values() {
            return (URI[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<Notify> r0 = ProtoAdapter.newMessageAdapter(Notify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = URI.DO_NOT_USE;
    }

    public Notify(Header r9, URI r10, int r11, ApplyStickyNotify r12, RemoveStickyNotify r13, ClearStickyNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Notify(Header r2, URI r3, int r4, ApplyStickyNotify r5, RemoveStickyNotify r6, ClearStickyNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.apply_sticky = r5;
        this.remove_sticky = r6;
        this.clear_sticky = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Notify) == true) goto L8;
        return false;
    L8:
        Notify r6 = (Notify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.apply_sticky, r6.apply_sticky) == false) goto L23;
        if (Internal.equals(this.remove_sticky, r6.remove_sticky) == false) goto L23;
        if (Internal.equals(this.clear_sticky, r6.clear_sticky) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        URI r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        ApplyStickyNotify r9 = this.apply_sticky;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        RemoveStickyNotify r12 = this.remove_sticky;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        ClearStickyNotify r15 = this.clear_sticky;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.apply_sticky = this.apply_sticky;
        r0.remove_sticky = this.remove_sticky;
        r0.clear_sticky = this.clear_sticky;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
