# Repertory Sources and Import Rules

## Selected primary source

**Kent's Repertory of the Homoeopathic Materia Medica, 1897 edition, two volumes.**

Internet Archive items:

- Volume 1: `b20416234_001` — https://archive.org/details/b20416234_001
- Volume 2: `b20416234_002` — https://archive.org/details/b20416234_002

Rights metadata identifies the works as available under the **Creative Commons Public Domain Mark**. The two volumes were checked during planning and cover printed pages 1 through 1348 when combined.

Available files per volume include:

- DjVu full text
- DjVu XML with page/word structure
- EPUB
- Text PDF for proofreading
- Source and rights metadata

The planning download was verified: EPUB integrity passed, DjVu XML parsed successfully, and PDF files were valid. Binary source files are not committed to this repository.

## Additional candidate sources

### Boericke's Pocket Manual, 1906

Includes a repertory compiled by Oscar E. Boericke. Internet Archive metadata marks the US copy as `NOT_IN_COPYRIGHT` and provides full text, EPUB, and PDF downloads.

- https://archive.org/details/pocketmanualhom00boergoog

### Allen's Keynotes and Characteristics, 1898

Keynotes/materia medica reference, not a repertory. Internet Archive metadata states that the Library of Congress is unaware of any copyright restrictions.

- https://archive.org/details/keynotescharact00alle

## Structured dataset leads

- `su4532/kent-repertory-explorer` contains SQLite/JSON/JSONL exports and MIT-licensed software. Its README describes an OCR edition with inferred hierarchy, not a fully proofread transcription. Data provenance and license scope in `NOTICE` must be reviewed before use.
- `drsamonline/Repertorium-Publicum` contains structured offline data, but the dataset is GPL v3 and is not Kent's 1897 first edition. It is not a public-domain source.

## Import rules

1. Preserve source title, edition, volume, printed page, scan page, and source URL for every imported record.
2. Treat OCR output as unverified until cleanup and validation are complete.
3. Do not directly import raw OCR into clinical screens or the deterministic safety engine.
4. Validate rubric hierarchy, remedy mappings, grades, and cross-references before release.
5. Obtain clinical review of the imported knowledge base.
6. Do not add proprietary repertories or modern edited datasets without explicit rights review.
7. Public-domain status can vary by jurisdiction; complete legal review for target release countries before commercial distribution.
