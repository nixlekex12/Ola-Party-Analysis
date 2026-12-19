package common;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Biz extends AndroidMessage<Biz, Builder> {
    public static final ProtoAdapter<Biz> ADAPTER = null;
    public static final Parcelable.Creator<Biz> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.BizAction#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<BizAction> biz_actions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final Map<String, ByteString> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final Map<String, ByteString> biz_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> types;

    public static final class Builder extends Message.Builder<Biz, Builder> {
        public List<BizAction> biz_actions;
        public Map<String, ByteString> biz_ext;
        public Map<String, ByteString> biz_infos;
        public List<Long> types;

        public Builder() {
            this.types = Internal.newMutableList();
            this.biz_actions = Internal.newMutableList();
            this.biz_infos = Internal.newMutableMap();
            this.biz_ext = Internal.newMutableMap();
        }

        public Builder biz_actions(List<BizAction> r1) {
            Internal.checkElementsNotNull(r1);
            this.biz_actions = r1;
            return this;
        }

        public Builder biz_ext(Map<String, ByteString> r1) {
            Internal.checkElementsNotNull(r1);
            this.biz_ext = r1;
            return this;
        }

        public Builder biz_infos(Map<String, ByteString> r1) {
            Internal.checkElementsNotNull(r1);
            this.biz_infos = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Biz build() {
            return new Biz(this.types, this.biz_actions, this.biz_infos, this.biz_ext, super.buildUnknownFields());
        }

        public Builder types(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.types = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Biz> r0 = ProtoAdapter.newMessageAdapter(Biz.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Biz(List<Long> r7, List<BizAction> r8, Map<String, ByteString> r9, Map<String, ByteString> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Biz(List<Long> r2, List<BizAction> r3, Map<String, ByteString> r4, Map<String, ByteString> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.types = Internal.immutableCopyOf("types", r2);
        this.biz_actions = Internal.immutableCopyOf("biz_actions", r3);
        this.biz_infos = Internal.immutableCopyOf("biz_infos", r4);
        this.biz_ext = Internal.immutableCopyOf("biz_ext", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Biz) == true) goto L8;
        return false;
    L8:
        Biz r6 = (Biz) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.types.equals(r6.types) == false) goto L19;
        if (this.biz_actions.equals(r6.biz_actions) == false) goto L19;
        if (this.biz_infos.equals(r6.biz_infos) == false) goto L19;
        if (this.biz_ext.equals(r6.biz_ext) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((((((unknownFields().hashCode() * 37) + this.types.hashCode()) * 37) + this.biz_actions.hashCode()) * 37) + this.biz_infos.hashCode()) * 37) + this.biz_ext.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.types = Internal.copyOf(this.types);
        r0.biz_actions = Internal.copyOf(this.biz_actions);
        r0.biz_infos = Internal.copyOf(this.biz_infos);
        r0.biz_ext = Internal.copyOf(this.biz_ext);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
