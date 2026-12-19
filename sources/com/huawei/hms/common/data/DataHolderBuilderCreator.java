package com.huawei.hms.common.data;

import android.content.ContentValues;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
final class DataHolderBuilderCreator extends DataHolder.Builder {
    DataHolderBuilderCreator(String[] r1, String r2) {
        super(r1, null, null);
    }

    @Override // com.huawei.hms.common.data.DataHolder.Builder
    public final DataHolder.Builder setDataForContentValuesHashMap(HashMap<String, Object> r2) {
        throw new UnsupportedOperationException("DataHolderBuilderCreator unsupported setDataForContentValuesHashMap");
    }

    @Override // com.huawei.hms.common.data.DataHolder.Builder
    public final DataHolder.Builder withRow(ContentValues r2) {
        throw new UnsupportedOperationException("DataHolderBuilderCreator unsupported withRow");
    }
}
