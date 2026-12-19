package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CustomizedBackgroundInfo extends AndroidMessage<CustomizedBackgroundInfo, Builder> {
    public static final ProtoAdapter<CustomizedBackgroundInfo> ADAPTER = null;
    public static final Parcelable.Creator<CustomizedBackgroundInfo> CREATOR = null;
    public static final Integer DEFAULT_BG_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.srv.celebration.BGInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<BGInfo> bg_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer bg_type;

    public static final class Builder extends Message.Builder<CustomizedBackgroundInfo, Builder> {
        public List<BGInfo> bg_infos;
        public int bg_type;

        public Builder() {
            this.bg_infos = Internal.newMutableList();
        }

        public Builder bg_infos(List<BGInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.bg_infos = r1;
            return this;
        }

        public Builder bg_type(Integer r1) {
            this.bg_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CustomizedBackgroundInfo build() {
            return new CustomizedBackgroundInfo(Integer.valueOf(this.bg_type), this.bg_infos, super.buildUnknownFields());
        }
    }

    static {
        ProtoAdapter<CustomizedBackgroundInfo> r0 = ProtoAdapter.newMessageAdapter(CustomizedBackgroundInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BG_TYPE = 0;
    }

    public CustomizedBackgroundInfo(Integer r2, List<BGInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public CustomizedBackgroundInfo(Integer r2, List<BGInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.bg_type = r2;
        this.bg_infos = Internal.immutableCopyOf("bg_infos", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CustomizedBackgroundInfo) == true) goto L8;
        return false;
    L8:
        CustomizedBackgroundInfo r6 = (CustomizedBackgroundInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.bg_type, r6.bg_type) == false) goto L15;
        if (this.bg_infos.equals(r6.bg_infos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.bg_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.bg_infos.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.bg_type = this.bg_type.intValue();
        r0.bg_infos = Internal.copyOf(this.bg_infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
