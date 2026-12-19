"""Run with python3 checks/verify.py build/libs/legacy-kill-engine-6.1.0+1.21.11.jar"""
import json, sys, zipfile
from pathlib import Path
with zipfile.ZipFile(sys.argv[1]) as jar:
    assert jar.testzip() is None
    meta=json.loads(jar.read("fabric.mod.json"))
    assert meta['environment']=='client' and meta['version']=='6.1.0+1.21.11'
    assert meta['depends']['minecraft']=='1.21.11'
    assert not any('Probe.class' in name for name in jar.namelist())
    for name in ['Engine','Art','Cinema','Integration','Menu','Prefs','mixin/Events','Signature','Divine','Duel','Quest','Relics','Wild','Mecha','Veil']:
        assert jar.read('dev/testmaster7/kill/'+name+'.class')[:4]==bytes.fromhex('cafebabe')
    for png in ('icon','pixel'):
        assert jar.read('assets/legacykill/'+png+'.png').startswith(b'\x89PNG')
    for lang in ['es_es','en_us','ja_jp','de_de','fr_fr','ru_ru']:
        path='assets/legacykill/'+lang+'.txt'
        content=jar.read(path)
        assert content==(Path(__file__).resolve().parents[1]/'src/main/resources'/path).read_bytes()
        words=content.decode().strip().split('|')
        assert len(words)==389 and len(set(words[:370]))==370 and all(w.strip() for w in words)
        assert json.loads(jar.read('assets/legacykill/lang/'+lang+'.json'))['key.legacykill.menu']
        assert words[386] and words[387] and words[388]
        print(lang,words[47],words[369])
    print('PASS')
