package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AnchorCharmNotify extends AndroidMessage<AnchorCharmNotify, Builder> {
    public static final ProtoAdapter<AnchorCharmNotify> ADAPTER = null;
    public static final Parcelable.Creator<AnchorCharmNotify> CREATOR = null;
    public static final Long DEFAULT_CHARM = null;
    public static final Integer DEFAULT_VIEWER_UPDATE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ViewerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<ViewerInfo> add_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long charm;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ViewerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<ViewerInfo> del_infos;

    @WireField(adapter = "net.ihago.money.api.anchorlevel.ViewerInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<ViewerInfo> top_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer viewer_update_type;

    public static final class Builder extends Message.Builder<AnchorCharmNotify, Builder> {
        public List<ViewerInfo> add_infos;
        public long charm;
        public List<ViewerInfo> del_infos;
        public List<ViewerInfo> top_infos;
        public int viewer_update_type;

        public Builder() {
            this.top_infos = Internal.newMutableList();
            this.add_infos = Internal.newMutableList();
            this.del_infos = Internal.newMutableList();
        }

        public Builder add_infos(List<ViewerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.add_infos = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AnchorCharmNotify build() {
            return new AnchorCharmNotify(Long.valueOf(this.charm), Integer.valueOf(this.viewer_update_type), this.top_infos, this.add_infos, this.del_infos, super.buildUnknownFields());
        }

        public Builder charm(Long r3) {
            this.charm = r3.longValue();
            return this;
        }

        public Builder del_infos(List<ViewerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.del_infos = r1;
            return this;
        }

        public Builder top_infos(List<ViewerInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.top_infos = r1;
            return this;
        }

        public Builder viewer_update_type(Integer r1) {
            this.viewer_update_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AnchorCharmNotify> r0 = ProtoAdapter.newMessageAdapter(AnchorCharmNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM = 0L;
        DEFAULT_VIEWER_UPDATE_TYPE = 0;
    }

    public AnchorCharmNotify(Long r8, Integer r9, List<ViewerInfo> r10, List<ViewerInfo> r11, List<ViewerInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public AnchorCharmNotify(Long r2, Integer r3, List<ViewerInfo> r4, List<ViewerInfo> r5, List<ViewerInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.charm = r2;
        this.viewer_update_type = r3;
        this.top_infos = Internal.immutableCopyOf("top_infos", r4);
        this.add_infos = Internal.immutableCopyOf("add_infos", r5);
        this.del_infos = Internal.immutableCopyOf("del_infos", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnchorCharmNotify) == true) goto L8;
        return false;
    L8:
        AnchorCharmNotify r6 = (AnchorCharmNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.charm, r6.charm) == false) goto L21;
        if (Internal.equals(this.viewer_update_type, r6.viewer_update_type) == false) goto L21;
        if (this.top_infos.equals(r6.top_infos) == false) goto L21;
        if (this.add_infos.equals(r6.add_infos) == false) goto L21;
        if (this.del_infos.equals(r6.del_infos) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.charm;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.viewer_update_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((r5 + r3) * 37) + this.top_infos.hashCode()) * 37) + this.add_infos.hashCode()) * 37) + this.del_infos.hashCode();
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
        r0.charm = this.charm.longValue();
        r0.viewer_update_type = this.viewer_update_type.intValue();
        r0.top_infos = Internal.copyOf(this.top_infos);
        r0.add_infos = Internal.copyOf(this.add_infos);
        r0.del_infos = Internal.copyOf(this.del_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
