package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Egg extends AndroidMessage<Egg, Builder> {
    public static final ProtoAdapter<Egg> ADAPTER = null;
    public static final Parcelable.Creator<Egg> CREATOR = null;
    public static final String DEFAULT_EGG_BEGIN = "";
    public static final String DEFAULT_EGG_END = "";
    public static final Integer DEFAULT_EGG_ID = null;
    public static final String DEFAULT_EGG_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String egg_begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String egg_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer egg_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String egg_url;

    public static final class Builder extends Message.Builder<Egg, Builder> {
        public String egg_begin;
        public String egg_end;
        public int egg_id;
        public String egg_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Egg build() {
            return new Egg(Integer.valueOf(this.egg_id), this.egg_url, this.egg_begin, this.egg_end, super.buildUnknownFields());
        }

        public Builder egg_begin(String r1) {
            this.egg_begin = r1;
            return this;
        }

        public Builder egg_end(String r1) {
            this.egg_end = r1;
            return this;
        }

        public Builder egg_id(Integer r1) {
            this.egg_id = r1.intValue();
            return this;
        }

        public Builder egg_url(String r1) {
            this.egg_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Egg> r0 = ProtoAdapter.newMessageAdapter(Egg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_EGG_ID = 0;
    }

    public Egg(Integer r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Egg(Integer r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.egg_id = r2;
        this.egg_url = r3;
        this.egg_begin = r4;
        this.egg_end = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Egg) == true) goto L8;
        return false;
    L8:
        Egg r6 = (Egg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.egg_id, r6.egg_id) == false) goto L19;
        if (Internal.equals(this.egg_url, r6.egg_url) == false) goto L19;
        if (Internal.equals(this.egg_begin, r6.egg_begin) == false) goto L19;
        if (Internal.equals(this.egg_end, r6.egg_end) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.egg_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.egg_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.egg_begin;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.egg_end;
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
        r0.egg_id = this.egg_id.intValue();
        r0.egg_url = this.egg_url;
        r0.egg_begin = this.egg_begin;
        r0.egg_end = this.egg_end;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
