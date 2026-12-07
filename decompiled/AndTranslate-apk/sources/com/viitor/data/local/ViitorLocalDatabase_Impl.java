package com.viitor.data.local;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViitorLocalDatabase_Impl.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0014J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0014J*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u001a\u0010\u0011\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\u0012\u0004\u0012\u00020\u00140\u0012H\u0016J\u0016\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u00130\u0016H\u0016J*\u0010\u0017\u001a$\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u0013\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00130\u000f0\u0012H\u0014J\b\u0010\u0019\u001a\u00020\u0005H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/viitor/data/local/ViitorLocalDatabase_Impl;", "Lcom/viitor/data/local/ViitorLocalDatabase;", "()V", "_vocabularyDao", "Lkotlin/Lazy;", "Lcom/viitor/data/local/VocabularyDao;", "clearAllTables", "", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "createOpenHelper", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "config", "Landroidx/room/DatabaseConfiguration;", "getAutoMigrations", "", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "", "Ljava/lang/Class;", "Landroidx/room/migration/AutoMigrationSpec;", "getRequiredAutoMigrationSpecs", "", "getRequiredTypeConverters", "", "vocabularyDao", "android_debug"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes12.dex */
public final class ViitorLocalDatabase_Impl extends ViitorLocalDatabase {
    private final Lazy<VocabularyDao> _vocabularyDao = LazyKt.lazy(new Function0<VocabularyDao_Impl>() { // from class: com.viitor.data.local.ViitorLocalDatabase_Impl$_vocabularyDao$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final VocabularyDao_Impl invoke() {
            return new VocabularyDao_Impl(ViitorLocalDatabase_Impl.this);
        }
    });

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate() { // from class: com.viitor.data.local.ViitorLocalDatabase_Impl$createOpenHelper$_openCallback$1
            {
                super(4);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("CREATE TABLE IF NOT EXISTS `vocabulary_vault` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `word` TEXT NOT NULL, `tras2layer` TEXT, `origin1layer` TEXT, `anchorTimeMs` INTEGER NOT NULL, `videoId` TEXT, `timestamp` INTEGER NOT NULL, `source` TEXT NOT NULL, `nextReviewAt` INTEGER NOT NULL, `wrongCount` INTEGER NOT NULL, `reviewIntervalDays` INTEGER NOT NULL)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b19639b785242b6200a987e0263f37a1')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase db) {
                List<RoomDatabase.Callback> _callbacks;
                Intrinsics.checkNotNullParameter(db, "db");
                db.execSQL("DROP TABLE IF EXISTS `vocabulary_vault`");
                _callbacks = ViitorLocalDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(SupportSQLiteDatabase db) {
                List<RoomDatabase.Callback> _callbacks;
                Intrinsics.checkNotNullParameter(db, "db");
                _callbacks = ViitorLocalDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase db) {
                List<RoomDatabase.Callback> _callbacks;
                Intrinsics.checkNotNullParameter(db, "db");
                ViitorLocalDatabase_Impl.this.mDatabase = db;
                ViitorLocalDatabase_Impl.this.internalInitInvalidationTracker(db);
                _callbacks = ViitorLocalDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                HashMap _columnsVocabularyVault = new HashMap(11);
                _columnsVocabularyVault.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, 1));
                _columnsVocabularyVault.put("word", new TableInfo.Column("word", "TEXT", true, 0, null, 1));
                _columnsVocabularyVault.put("tras2layer", new TableInfo.Column("tras2layer", "TEXT", false, 0, null, 1));
                _columnsVocabularyVault.put("origin1layer", new TableInfo.Column("origin1layer", "TEXT", false, 0, null, 1));
                _columnsVocabularyVault.put("anchorTimeMs", new TableInfo.Column("anchorTimeMs", "INTEGER", true, 0, null, 1));
                _columnsVocabularyVault.put("videoId", new TableInfo.Column("videoId", "TEXT", false, 0, null, 1));
                _columnsVocabularyVault.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                _columnsVocabularyVault.put("source", new TableInfo.Column("source", "TEXT", true, 0, null, 1));
                _columnsVocabularyVault.put("nextReviewAt", new TableInfo.Column("nextReviewAt", "INTEGER", true, 0, null, 1));
                _columnsVocabularyVault.put("wrongCount", new TableInfo.Column("wrongCount", "INTEGER", true, 0, null, 1));
                _columnsVocabularyVault.put("reviewIntervalDays", new TableInfo.Column("reviewIntervalDays", "INTEGER", true, 0, null, 1));
                HashSet _foreignKeysVocabularyVault = new HashSet(0);
                HashSet _indicesVocabularyVault = new HashSet(0);
                TableInfo _infoVocabularyVault = new TableInfo("vocabulary_vault", _columnsVocabularyVault, _foreignKeysVocabularyVault, _indicesVocabularyVault);
                TableInfo _existingVocabularyVault = TableInfo.INSTANCE.read(db, "vocabulary_vault");
                if (!_infoVocabularyVault.equals(_existingVocabularyVault)) {
                    return new RoomOpenHelper.ValidationResult(false, "vocabulary_vault(com.viitor.data.local.VocabularyEntity).\n Expected:\n" + _infoVocabularyVault + "\n Found:\n" + _existingVocabularyVault);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "b19639b785242b6200a987e0263f37a1", "53d0da550ec288325e2c56928e9ef2d3");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.INSTANCE.builder(config.context).name(config.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap _shadowTablesMap = new HashMap(0);
        HashMap _viewTables = new HashMap(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "vocabulary_vault");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `vocabulary_vault`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<? extends Object>, List<Class<? extends Object>>> getRequiredTypeConverters() {
        HashMap _typeConvertersMap = new HashMap();
        _typeConvertersMap.put(VocabularyDao.class, VocabularyDao_Impl.INSTANCE.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        HashSet _autoMigrationSpecsSet = new HashSet();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        List _autoMigrations = new ArrayList();
        return _autoMigrations;
    }

    @Override // com.viitor.data.local.ViitorLocalDatabase
    public VocabularyDao vocabularyDao() {
        return this._vocabularyDao.getValue();
    }
}
