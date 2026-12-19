package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ModelInfo extends AndroidMessage<ModelInfo, Builder> {
    public static final ProtoAdapter<ModelInfo> ADAPTER = null;
    public static final Parcelable.Creator<ModelInfo> CREATOR = null;
    public static final Integer DEFAULT_MODEL = null;
    public static final String DEFAULT_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer model;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    public static final class Builder extends Message.Builder<ModelInfo, Builder> {
        public int model;
        public String name;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ModelInfo build() {
            return new ModelInfo(Integer.valueOf(this.model), this.name, super.buildUnknownFields());
        }

        public Builder model(Integer r1) {
            this.model = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ModelInfo> r0 = ProtoAdapter.newMessageAdapter(ModelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_MODEL = 0;
    }

    public ModelInfo(Integer r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ModelInfo(Integer r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.model = r2;
        this.name = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ModelInfo) == true) goto L8;
        return false;
    L8:
        ModelInfo r6 = (ModelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.model, r6.model) == false) goto L15;
        if (Internal.equals(this.name, r6.name) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.model;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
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
        r0.model = this.model.intValue();
        r0.name = this.name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
