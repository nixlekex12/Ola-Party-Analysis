package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyTheme extends AndroidMessage<FamilyTheme, Builder> {
    public static final ProtoAdapter<FamilyTheme> ADAPTER = null;
    public static final Parcelable.Creator<FamilyTheme> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.mgr.FamilyThemeInfo#ADAPTER", tag = 1)
    public final FamilyThemeInfo first_type;

    @WireField(adapter = "net.ihago.channel.srv.mgr.FamilyThemeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<FamilyThemeInfo> second_types;

    public static final class Builder extends Message.Builder<FamilyTheme, Builder> {
        public FamilyThemeInfo first_type;
        public List<FamilyThemeInfo> second_types;

        public Builder() {
            this.second_types = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyTheme build() {
            return new FamilyTheme(this.first_type, this.second_types, super.buildUnknownFields());
        }

        public Builder first_type(FamilyThemeInfo r1) {
            this.first_type = r1;
            return this;
        }

        public Builder second_types(List<FamilyThemeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.second_types = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyTheme> r0 = ProtoAdapter.newMessageAdapter(FamilyTheme.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public FamilyTheme(FamilyThemeInfo r2, List<FamilyThemeInfo> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public FamilyTheme(FamilyThemeInfo r2, List<FamilyThemeInfo> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.first_type = r2;
        this.second_types = Internal.immutableCopyOf("second_types", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyTheme) == true) goto L8;
        return false;
    L8:
        FamilyTheme r6 = (FamilyTheme) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L15;
        if (this.second_types.equals(r6.second_types) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        FamilyThemeInfo r2 = this.first_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.second_types.hashCode();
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
        r0.first_type = this.first_type;
        r0.second_types = Internal.copyOf(this.second_types);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
