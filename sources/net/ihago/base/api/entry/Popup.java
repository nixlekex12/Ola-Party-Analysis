package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Popup extends AndroidMessage<Popup, Builder> {
    public static final ProtoAdapter<Popup> ADAPTER = null;
    public static final Parcelable.Creator<Popup> CREATOR = null;
    public static final String DEFAULT_H5_URL = "";
    public static final String DEFAULT_ID = "";
    public static final Integer DEFAULT_T = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String h5_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "net.ihago.base.api.entry.NativePop#ADAPTER", tag = 21)
    public final NativePop native_;

    @WireField(adapter = "net.ihago.base.api.entry.Show#ADAPTER", tag = 3)
    public final Show show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 4)
    public final List<Integer> show_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer t;

    public static final class Builder extends Message.Builder<Popup, Builder> {
        public String h5_url;
        public String id;
        public NativePop native_;
        public Show show;
        public List<Integer> show_location;
        public int t;

        public Builder() {
            this.show_location = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Popup build() {
            return new Popup(this.id, Integer.valueOf(this.t), this.show, this.show_location, this.h5_url, this.native_, super.buildUnknownFields());
        }

        public Builder h5_url(String r1) {
            this.h5_url = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder native_(NativePop r1) {
            this.native_ = r1;
            return this;
        }

        public Builder show(Show r1) {
            this.show = r1;
            return this;
        }

        public Builder show_location(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.show_location = r1;
            return this;
        }

        public Builder t(Integer r1) {
            this.t = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Popup> r0 = ProtoAdapter.newMessageAdapter(Popup.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_T = 0;
    }

    public Popup(String r9, Integer r10, Show r11, List<Integer> r12, String r13, NativePop r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Popup(String r2, Integer r3, Show r4, List<Integer> r5, String r6, NativePop r7, ByteString r8) {
        super(ADAPTER, r8);
        this.id = r2;
        this.t = r3;
        this.show = r4;
        this.show_location = Internal.immutableCopyOf("show_location", r5);
        this.h5_url = r6;
        this.native_ = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Popup) == true) goto L8;
        return false;
    L8:
        Popup r6 = (Popup) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L23;
        if (Internal.equals(this.t, r6.t) == false) goto L23;
        if (Internal.equals(this.show, r6.show) == false) goto L23;
        if (this.show_location.equals(r6.show_location) == false) goto L23;
        if (Internal.equals(this.h5_url, r6.h5_url) == false) goto L23;
        if (Internal.equals(this.native_, r6.native_) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.t;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Show r9 = this.show;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.show_location.hashCode()) * 37;
        String r12 = this.h5_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        NativePop r15 = this.native_;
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
        r0.id = this.id;
        r0.t = this.t.intValue();
        r0.show = this.show;
        r0.show_location = Internal.copyOf(this.show_location);
        r0.h5_url = this.h5_url;
        r0.native_ = this.native_;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
