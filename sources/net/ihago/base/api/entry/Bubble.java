package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Bubble extends AndroidMessage<Bubble, Builder> {
    public static final ProtoAdapter<Bubble> ADAPTER = null;
    public static final Parcelable.Creator<Bubble> CREATOR = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_TXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "net.ihago.base.api.entry.Show#ADAPTER", tag = 4)
    public final Show show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String txt;

    public static final class Builder extends Message.Builder<Bubble, Builder> {
        public String icon;
        public String id;
        public Show show;
        public String txt;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Bubble build() {
            return new Bubble(this.id, this.txt, this.icon, this.show, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder show(Show r1) {
            this.show = r1;
            return this;
        }

        public Builder txt(String r1) {
            this.txt = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Bubble> r0 = ProtoAdapter.newMessageAdapter(Bubble.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Bubble(String r7, String r8, String r9, Show r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Bubble(String r2, String r3, String r4, Show r5, ByteString r6) {
        super(ADAPTER, r6);
        this.id = r2;
        this.txt = r3;
        this.icon = r4;
        this.show = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Bubble) == true) goto L8;
        return false;
    L8:
        Bubble r6 = (Bubble) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L19;
        if (Internal.equals(this.txt, r6.txt) == false) goto L19;
        if (Internal.equals(this.icon, r6.icon) == false) goto L19;
        if (Internal.equals(this.show, r6.show) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.txt;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Show r12 = this.show;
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
        r0.id = this.id;
        r0.txt = this.txt;
        r0.icon = this.icon;
        r0.show = this.show;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
