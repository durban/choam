/*
 * SPDX-License-Identifier: Apache-2.0
 * Copyright 2016-2026 Daniel Urban and contributors listed in NOTICE.txt
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import org.typelevel.sbt.gha.UseRef

object GhActions {

  val uploadArtifactRef: UseRef.Public =
    UseRef.Public("actions", "upload-artifact", "043fb46d1a93c77aae656e7c1c64a875d1fc6a0a") // 7.0.1

  val sbtDepSubmVer = "3.2.3"

  val additionalParams: Map[(String, String), Map[String, String]] = Map(
    ("actions", "checkout") -> Map("persist-credentials" -> "false"),
    ("scalacenter", "sbt-dependency-submission") -> Map("sbt-plugin-version" -> sbtDepSubmVer),
  )

  val refVersionMapping: Map[(String, String), String] = Map(
    ("actions", "cache") -> "55cc8345863c7cc4c66a329aec7e433d2d1c52a9", // 6.1.0; sbt/setup-sbt is pinned to this
    ("actions", "checkout") -> "3d3c42e5aac5ba805825da76410c181273ba90b1", // 7.0.1
    ("actions", "setup-java") -> "d1374f8ac74474200d16ef8ecee22c7ae7a51880", // 6.3.0
    (uploadArtifactRef.owner, uploadArtifactRef.repo) -> uploadArtifactRef.ref,
    ("sbt", "setup-sbt") -> "95665340d6dfc3a033181b5434050fc8f64a0fa3", // 1.6.0
    ("scalacenter", "sbt-dependency-submission") -> "d84eef4c09e633bcf5f113bcad7fd5e9af1baee9", // 3.2.3, see above
    ("carabiner-dev", "actions/ampel/verify") -> "32587e82f960d49b36101e8c45d1956e511965d3", // 1.2.9; sbt/setup-sbt is pinned to this
    ("carabiner-dev", "actions/install/ampel") -> "d6d91c5c88723021a8798392cb9780c89ff6fdad", // 1.2.7 (?)
    ("carabiner-dev", "actions/install/download-and-verify") -> "2fec8bd8e1dcfdea26080648070b4827f1fa0584", // 1.2.6 (?)
    ("carabiner-dev", "actions/install/ampel-bootstrap") -> "16009dca48ac369882d4333f1d15d7cd3a4ded31", // 1.2.4 (?)
  )
}
